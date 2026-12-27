// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bt6(ma7 ma7Var, l97 l97Var, Runnable runnable) {
        this.a = (byte) 25;
        this.b = ma7Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        an7 an7Var;
        long U;
        long S;
        float f;
        float f2;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        vra vraVar;
        byte b = 3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ht6 ht6Var = (ht6) this.b;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) this.c;
                i = ((e) ht6Var.U).currentAccount;
                wp7 w1 = wp7.w1(i);
                if (fileLocation != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(gk4.B(4));
                    sb.append("/");
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    w1.L2 = uwb.j(sb, fileLocation.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    break;
                }
                break;
            case 1:
                it6 it6Var = (it6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                vu6 vu6Var = it6Var.K;
                vu6Var.O1(false, true);
                if (tL_error == null) {
                    if (it6Var.r != null && it6Var.s != null && it6Var.w != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("phoneFormated", it6Var.r);
                        bundle.putString("phoneHash", it6Var.s);
                        bundle.putString("code", it6Var.w);
                        vu6Var.a2(5, true, bundle, false);
                        break;
                    } else {
                        vu6Var.a2(0, true, null, true);
                        break;
                    }
                } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
                    vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131745676, "ResetAccountCancelledAlert"));
                    break;
                } else {
                    vu6Var.P1(oo6.M0(2131745632, null), tL_error.text);
                    break;
                }
                break;
            case 2:
                ((au6) this.b).y0.S1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                break;
            case 3:
                ((au6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                break;
            case 4:
                au6 au6Var = (au6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = oo6.M0(2131752522, null);
                alertDialog$Builder.a.X = oo6.a0("CancelLinkSuccess", null, 2131752523, uwb.k(new StringBuilder("+"), au6Var.b, wm8.g()));
                alertDialog$Builder.j(oo6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new wt6(au6Var, b));
                alertDialog$Builder.o();
                break;
            case 5:
                au6 au6Var2 = (au6) this.b;
                Runnable runnable = (Runnable) this.c;
                io2 io2Var = au6Var2.f;
                int i2 = 0;
                while (true) {
                    vo2[] vo2VarArr = io2Var.f;
                    if (i2 >= vo2VarArr.length) {
                        runnable.run();
                        io2Var.e = false;
                        break;
                    } else {
                        vo2VarArr[i2].E(0.0f);
                        i2++;
                    }
                }
            case 6:
                ((dq3) this.b).a((String) this.c);
                break;
            case 7:
                uu6 uu6Var = (uu6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                vu6 vu6Var2 = uu6Var.m0;
                SharedPreferences g1 = wp7.g1();
                if (g1.getBoolean("firstloginshow", true) || vu6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    g1.edit().putBoolean("firstloginshow", false).commit();
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vu6Var2.getParentActivity());
                    int i3 = fqd.F5;
                    alertDialog$Builder2.l(R.raw.incoming_calls, 46, fqd.v0(null, i3, false), null);
                    alertDialog$Builder2.m(i3, null);
                    alertDialog$Builder2.j(oo6.M0(2131751694, "Continue"), null);
                    String M0 = oo6.M0(2131754231, "AllowFillNumber");
                    df dfVar = alertDialog$Builder2.a;
                    dfVar.X = M0;
                    vu6Var2.n = vu6Var2.showDialog(dfVar, true, null);
                    vu6Var2.g0 = true;
                    break;
                } else {
                    vu6Var2.i0++;
                    try {
                        vu6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        vu6Var2.V1();
                        return;
                    }
                }
                break;
            case 8:
                uu6 uu6Var2 = (uu6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (uu6Var2.o()) {
                    df dfVar2 = new df(3, null, uu6Var2.getContext());
                    dfVar2.setOnCancelListener(new tu0(cancellationTokenSource, (byte) 12));
                    dfVar2.show();
                    uu6Var2.h0 = dfVar2;
                    break;
                }
                break;
            case 9:
                ((yu6) this.b).i0((df) this.c);
                break;
            case 10:
                hx6 hx6Var = (hx6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                hx6Var.g0 = false;
                if (tL_error2 == null) {
                    zw6 t0 = hx6Var.t0();
                    hx6Var.n0.clear();
                    hx6Var.v0(t0);
                    break;
                }
                break;
            case 11:
                yw6 yw6Var = (yw6) this.b;
                TLObject tLObject = (TLObject) this.c;
                hx6 hx6Var2 = yw6Var.a;
                zw6 t02 = hx6Var2.t0();
                hx6Var2.m0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = hx6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    hx6Var2.getMessagesStorage().B1(hx6Var2.d.invitesCount, hx6Var2.n);
                }
                hx6Var2.v0(t02);
                break;
            case 12:
                jz6 jz6Var = (jz6) this.b;
                if (!((boolean[]) this.c)[0] && (an7Var = jz6Var.U) != null) {
                    an7Var.run();
                }
                jz6Var.U = null;
                break;
            case 13:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i4 = mediaController.o0 + 1;
                    mediaController.o0 = i4;
                    cke ckeVar = mediaController.n0;
                    if (ckeVar != null) {
                        ckeVar.l0();
                    }
                    cke ckeVar2 = new cke(false, false);
                    mediaController.n0 = ckeVar2;
                    ckeVar2.N = new re((Object) mediaController, i4, (byte) 8);
                    ckeVar2.i0(Uri.fromFile(file), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    cke ckeVar3 = mediaController.n0;
                    if (ckeVar3 != null) {
                        ckeVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 14:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                gk4.I(k5Var.a).a0(tL_document, null, 1, 1);
                break;
            case 15:
                df dfVar3 = (df) this.b;
                Float f3 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    dfVar3.o((int) (f3.floatValue() * 100.0f));
                    break;
                } catch (Exception e3) {
                    lk4.g(e3, true);
                    return;
                }
            case 16:
                MediaController mediaController2 = (MediaController) this.b;
                hh7 hh7Var = (hh7) this.c;
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                mediaController2.P(hh7Var, true);
                break;
            case 17:
                x23 x23Var = (x23) this.b;
                hh7 hh7Var2 = (hh7) this.c;
                MediaController mediaController3 = (MediaController) x23Var.c;
                cke ckeVar4 = mediaController3.m0;
                if ((ckeVar4 != null || mediaController3.I0 != null) && !mediaController3.k0) {
                    try {
                        cke ckeVar5 = mediaController3.I0;
                        if (ckeVar5 != null) {
                            U = ckeVar5.U();
                            S = ((MediaController) x23Var.c).I0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = U;
                                f2 = ((MediaController) x23Var.c).I0.J() / f4;
                                f = S / f4;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = ckeVar4.U();
                            S = ((MediaController) x23Var.c).m0.S();
                            float f5 = U >= 0 ? S / U : 0.0f;
                            float J = ((MediaController) x23Var.c).m0.J() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) x23Var.c).x0 == 0.0f) {
                                f = f5;
                                f2 = J;
                            }
                        }
                        MediaController mediaController4 = (MediaController) x23Var.c;
                        hh7Var2.j0 = (int) (U / 1000);
                        hh7Var2.b0 = f;
                        hh7Var2.i0 = (int) (S / 1000);
                        hh7Var2.e0 = S;
                        hh7Var2.f0 = U;
                        hh7Var2.g0 = f2;
                        if (f >= 0.0f && mediaController4.r0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) x23Var.c;
                            if (elapsedRealtime - mediaController5.s0 >= 1000) {
                                String str = mediaController5.r0;
                                mediaController5.s0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new t07(str, f, (byte) 0));
                            }
                        }
                        q28.f(hh7Var2.K1).k(q28.g2, Integer.valueOf(hh7Var2.i1()), Float.valueOf(f));
                        break;
                    } catch (Exception e4) {
                        lk4.g(e4, true);
                        return;
                    }
                }
                break;
            case 18:
                b17 b17Var = (b17) this.b;
                hh7 hh7Var3 = (hh7) this.c;
                TLRPC.Document I0 = hh7Var3.I0();
                TLRPC.Document document = hh7Var3.n3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    b17Var.d.put(gk4.t(null, I0), hh7Var3);
                    gk4.I(b17Var.a.a).a0(I0, hh7Var3, 3, hh7.f6(hh7Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 19:
                c57 c57Var = (c57) this.b;
                fic ficVar = (fic) this.c;
                try {
                    c57Var.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    c57Var.getMessagesStorage().b.beginTransaction();
                    c57Var.getMessagesStorage().r1(ficVar.users, ficVar.chats, false, false);
                    SQLitePreparedStatement executeFast = c57Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i5 = 0; i5 < ficVar.categories.size(); i5++) {
                        n8c n8cVar = ficVar.categories.get(i5);
                        m8c m8cVar = n8cVar.category;
                        int i6 = m8cVar == m8c.c ? 1 : m8cVar == m8c.a ? 2 : m8cVar == m8c.b ? 3 : 0;
                        for (int i7 = 0; i7 < n8cVar.peers.size(); i7++) {
                            l8c l8cVar = n8cVar.peers.get(i7);
                            executeFast.requery();
                            executeFast.bindLong(1, hh7.F1(l8cVar.peer));
                            executeFast.bindInteger(2, i6);
                            executeFast.bindDouble(3, l8cVar.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    c57Var.getMessagesStorage().b.commitTransaction();
                    an.h3(new b27(c57Var, (byte) 9));
                    break;
                } catch (Exception e5) {
                    lk4.g(e5, true);
                    return;
                }
            case 20:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable2 != null) {
                    an.h3(runnable2);
                    break;
                }
                break;
            case 21:
                boolean[] zArr = (boolean[]) this.b;
                s37 s37Var = (s37) this.c;
                if (!zArr[0]) {
                    s37Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 22:
                c57 c57Var2 = (c57) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = c57Var2.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        c57Var2.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        an.h3(new x17(c57Var2, tL_messages_stickerSet, b2));
                        break;
                    }
                } catch (Throwable th) {
                    lk4.g(th, true);
                    return;
                }
                break;
            case 23:
                y15 y15Var = (y15) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = ((c57) y15Var.c).E0;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                break;
            case 24:
                is isVar = (is) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = ((c57) isVar.d).E0;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                q28.e().k(q28.d5, new Object[0]);
                break;
            case 25:
                ma7 ma7Var = (ma7) this.b;
                Runnable runnable3 = (Runnable) this.c;
                ma7Var.getClass();
                runnable3.run();
                break;
            case 26:
                ma7 ma7Var2 = (ma7) this.b;
                kw8 kw8Var = (kw8) this.c;
                eb7 eb7Var = ma7Var2.h;
                ma7Var2.t = kw8Var;
                fd4 fd4Var = new fd4(ma7Var2, kw8Var);
                kw8Var.y(fd4Var);
                ma7Var2.u = fd4Var;
                try {
                    eb7Var.l.p(0, kw8Var);
                } catch (RemoteException e6) {
                    flf.e("MediaSessionImpl", "Exception in using media1 API", e6);
                }
                ((u97) eb7Var.p.b).a.setActive(true);
                ma7Var2.s = new gw8(kw8Var.U(), 0, kw8Var.R0(), kw8Var.Q0(), kw8Var.Q0(), 0, kw8Var.k(), kw8Var.x0(), kw8Var.F0(), kw8Var.B(), kw8Var.T0(), 0, kw8Var.m0(18) ? kw8Var.g0() : f67.M, kw8Var.m0(22) ? kw8Var.D() : 1.0f, 1.0f, kw8Var.m0(21) ? kw8Var.F() : c20.i, 0, kw8Var.m0(28) ? kw8Var.h0() : f93.d, kw8Var.H(), kw8Var.m0(23) ? kw8Var.l() : 0, kw8Var.m0(23) && kw8Var.z0(), kw8Var.s(), 1, kw8Var.v0(), kw8Var.h(), kw8Var.g(), kw8Var.f(), kw8Var.U0(), kw8Var.O0(), kw8Var.X(), kw8Var.x(), kw8Var.m0(30) ? kw8Var.f0() : u4e.b, kw8Var.G0());
                ma7Var2.f(kw8Var.q());
                break;
            case 27:
                g06 g06Var = (g06) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    vraVar = (vra) g06Var.a;
                    v2h.l(vraVar, "SessionResult must not be null");
                } catch (InterruptedException e7) {
                    e = e7;
                    flf.h("MediaSessionLegacyStub", "Custom command failed", e);
                    vraVar = new vra(-1);
                } catch (CancellationException e8) {
                    flf.h("MediaSessionLegacyStub", "Custom command cancelled", e8);
                    vraVar = new vra(1);
                } catch (ExecutionException e9) {
                    e = e9;
                    flf.h("MediaSessionLegacyStub", "Custom command failed", e);
                    vraVar = new vra(-1);
                }
                resultReceiver.send(vraVar.a, vraVar.b);
                break;
            case 28:
                ((ey2) this.b).accept((nc7) this.c);
                break;
            default:
                l22 l22Var = (l22) this.b;
                n7 n7Var = (n7) this.c;
                l22Var.s0(true);
                n7Var.requestFocus();
                an.h3(new r56(n7Var, b));
                break;
        }
    }

    public /* synthetic */ bt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
