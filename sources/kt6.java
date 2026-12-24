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
import java.io.FileOutputStream;
import java.io.IOException;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class kt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kt6(ib7 ib7Var, ha7 ha7Var, Runnable runnable) {
        this.a = (byte) 26;
        this.b = ib7Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        xn7 xn7Var;
        long U;
        long S;
        float f;
        float f2;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        cta ctaVar;
        byte b = 3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                qt6 qt6Var = (qt6) this.b;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) this.c;
                i = ((e) qt6Var.U).currentAccount;
                pq7 v1 = pq7.v1(i);
                if (fileLocation != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ok4.B(4));
                    sb.append("/");
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    v1.L2 = xyb.i(sb, fileLocation.local_id, ".jpg");
                    v1.getFileLoader().k0(false, 16777216, v1.L2, true);
                    return;
                }
                return;
            case 1:
                rt6 rt6Var = (rt6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ev6 ev6Var = rt6Var.K;
                ev6Var.O1(false, true);
                if (tL_error != null) {
                    if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
                        ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131745673, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        ev6Var.P1(xo6.M0(2131745629, null), tL_error.text);
                        return;
                    }
                }
                if (rt6Var.r == null || rt6Var.s == null || rt6Var.w == null) {
                    ev6Var.a2(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", rt6Var.r);
                bundle.putString("phoneHash", rt6Var.s);
                bundle.putString("code", rt6Var.w);
                ev6Var.a2(5, true, bundle, false);
                return;
            case 2:
                ((iu6) this.b).y0.S1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 3:
                ((iu6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 4:
                iu6 iu6Var = (iu6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = xo6.M0(2131752522, null);
                alertDialog$Builder.a.X = xo6.a0("CancelLinkSuccess", null, 2131752523, xyb.j(new StringBuilder("+"), iu6Var.b, ao8.g()));
                alertDialog$Builder.j(xo6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new eu6(iu6Var, b));
                alertDialog$Builder.o();
                return;
            case 5:
                iu6 iu6Var2 = (iu6) this.b;
                Runnable runnable = (Runnable) this.c;
                ro2 ro2Var = iu6Var2.f;
                int i2 = 0;
                while (true) {
                    ep2[] ep2VarArr = ro2Var.f;
                    if (i2 >= ep2VarArr.length) {
                        runnable.run();
                        ro2Var.e = false;
                        return;
                    } else {
                        ep2VarArr[i2].E(0.0f);
                        i2++;
                    }
                }
            case 6:
                ((lq3) this.b).a((String) this.c);
                return;
            case 7:
                dv6 dv6Var = (dv6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ev6 ev6Var2 = dv6Var.m0;
                SharedPreferences f1 = pq7.f1();
                if (!f1.getBoolean("firstloginshow", true) && !ev6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    ev6Var2.i0++;
                    try {
                        ev6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        ev6Var2.V1();
                        return;
                    }
                }
                f1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ev6Var2.getParentActivity());
                int i3 = l8c.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, l8c.v0(null, i3, false), null);
                alertDialog$Builder2.m(i3, null);
                alertDialog$Builder2.j(xo6.M0(2131751694, "Continue"), null);
                String M0 = xo6.M0(2131754231, "AllowFillNumber");
                ef efVar = alertDialog$Builder2.a;
                efVar.X = M0;
                ev6Var2.n = ev6Var2.showDialog(efVar, true, null);
                ev6Var2.g0 = true;
                return;
            case 8:
                dv6 dv6Var2 = (dv6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (dv6Var2.o()) {
                    ef efVar2 = new ef(3, null, dv6Var2.getContext());
                    efVar2.setOnCancelListener(new zu0(cancellationTokenSource, (byte) 12));
                    efVar2.show();
                    dv6Var2.h0 = efVar2;
                    return;
                }
                return;
            case 9:
                ((hv6) this.b).h0((ef) this.c);
                return;
            case 10:
                qx6 qx6Var = (qx6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                qx6Var.g0 = false;
                if (tL_error2 == null) {
                    hx6 s0 = qx6Var.s0();
                    qx6Var.n0.clear();
                    qx6Var.u0(s0);
                    return;
                }
                return;
            case 11:
                gx6 gx6Var = (gx6) this.b;
                TLObject tLObject = (TLObject) this.c;
                qx6 qx6Var2 = gx6Var.a;
                hx6 s02 = qx6Var2.s0();
                qx6Var2.m0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = qx6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    qx6Var2.getMessagesStorage().A1(qx6Var2.d.invitesCount, qx6Var2.n);
                }
                qx6Var2.u0(s02);
                return;
            case 12:
                File file = (File) this.b;
                byte[] bArr = (byte[]) this.c;
                File file2 = new File(file.getPath() + ".tmp");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(bArr);
                        fileOutputStream.close();
                        file2.renameTo(file);
                        return;
                    } finally {
                    }
                } catch (IOException e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 13:
                f07 f07Var = (f07) this.b;
                if (!((boolean[]) this.c)[0] && (xn7Var = f07Var.U) != null) {
                    xn7Var.run();
                }
                f07Var.U = null;
                return;
            case 14:
                MediaController mediaController = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i4 = mediaController.o0 + 1;
                    mediaController.o0 = i4;
                    m2d m2dVar = mediaController.n0;
                    if (m2dVar != null) {
                        m2dVar.l0();
                    }
                    m2d m2dVar2 = new m2d(false, false);
                    mediaController.n0 = m2dVar2;
                    m2dVar2.N = new re((Object) mediaController, i4, (byte) 8);
                    m2dVar2.i0(Uri.fromFile(file3), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    return;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    m2d m2dVar3 = mediaController.n0;
                    if (m2dVar3 != null) {
                        m2dVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 15:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                ok4.I(k5Var.a).a0(tL_document, null, 1, 1);
                return;
            case 16:
                ef efVar3 = (ef) this.b;
                Float f3 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    efVar3.o((int) (f3.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    tk4.g(e4, true);
                    return;
                }
            case 17:
                MediaController mediaController2 = (MediaController) this.b;
                fi7 fi7Var = (fi7) this.c;
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                mediaController2.P(fi7Var, true);
                return;
            case 18:
                g33 g33Var = (g33) this.b;
                fi7 fi7Var2 = (fi7) this.c;
                MediaController mediaController3 = (MediaController) g33Var.c;
                m2d m2dVar4 = mediaController3.m0;
                if ((m2dVar4 == null && mediaController3.I0 == null) || mediaController3.k0) {
                    return;
                }
                try {
                    m2d m2dVar5 = mediaController3.I0;
                    if (m2dVar5 != null) {
                        U = m2dVar5.U();
                        S = ((MediaController) g33Var.c).I0.S();
                        if (S < 0 || U <= 0) {
                            return;
                        }
                        float f4 = U;
                        f2 = ((MediaController) g33Var.c).I0.J() / f4;
                        f = S / f4;
                        if (f >= 1.0f) {
                            return;
                        }
                    } else {
                        U = m2dVar4.U();
                        S = ((MediaController) g33Var.c).m0.S();
                        float f5 = U >= 0 ? S / U : 0.0f;
                        float J = ((MediaController) g33Var.c).m0.J() / U;
                        if (U == -9223372036854775807L || S < 0 || ((MediaController) g33Var.c).x0 != 0.0f) {
                            return;
                        }
                        f = f5;
                        f2 = J;
                    }
                    MediaController mediaController4 = (MediaController) g33Var.c;
                    fi7Var2.j0 = (int) (U / 1000);
                    fi7Var2.b0 = f;
                    fi7Var2.i0 = (int) (S / 1000);
                    fi7Var2.e0 = S;
                    fi7Var2.f0 = U;
                    fi7Var2.g0 = f2;
                    if (f >= 0.0f && mediaController4.r0 != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        MediaController mediaController5 = (MediaController) g33Var.c;
                        if (elapsedRealtime - mediaController5.s0 >= 1000) {
                            String str = mediaController5.r0;
                            mediaController5.s0 = SystemClock.elapsedRealtime();
                            Utilities.e.b(new o17(str, f, (byte) 0));
                        }
                    }
                    j38.f(fi7Var2.K1).k(j38.g2, Integer.valueOf(fi7Var2.i1()), Float.valueOf(f));
                    return;
                } catch (Exception e5) {
                    tk4.g(e5, true);
                    return;
                }
            case 19:
                w17 w17Var = (w17) this.b;
                fi7 fi7Var3 = (fi7) this.c;
                TLRPC.Document I0 = fi7Var3.I0();
                TLRPC.Document document = fi7Var3.n3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    w17Var.d.put(ok4.t(null, I0), fi7Var3);
                    ok4.I(w17Var.a.a).a0(I0, fi7Var3, 3, fi7.f6(fi7Var3.k) ? 2 : 0);
                    return;
                }
                return;
            case 20:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() != 0 || runnable2 == null) {
                    return;
                }
                cn.g3(runnable2);
                return;
            case 21:
                boolean[] zArr = (boolean[]) this.b;
                n47 n47Var = (n47) this.c;
                if (zArr[0]) {
                    return;
                }
                n47Var.run();
                zArr[0] = true;
                return;
            case 22:
                x57 x57Var = (x57) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = x57Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        x57Var.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.set == null) {
                        return;
                    }
                    cn.g3(new s27(x57Var, tL_messages_stickerSet, b2));
                    return;
                } catch (Throwable th) {
                    tk4.g(th, true);
                    return;
                }
            case 23:
                x57 x57Var2 = (x57) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    x57Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    x57Var2.getMessagesStorage().b.beginTransaction();
                    x57Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = x57Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i5 = 0; i5 < tL_contacts_topPeers.categories.size(); i5++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i5);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i6 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i7 = 0; i7 < tL_topPeerCategoryPeers.peers.size(); i7++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i7);
                            executeFast.requery();
                            executeFast.bindLong(1, fi7.F1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i6);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    x57Var2.getMessagesStorage().b.commitTransaction();
                    cn.g3(new w27(x57Var2, (byte) 6));
                    return;
                } catch (Exception e6) {
                    tk4.g(e6, true);
                    return;
                }
            case 24:
                f25 f25Var = (f25) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = ((x57) f25Var.c).E0;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                return;
            case 25:
                ks ksVar = (ks) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = ((x57) ksVar.d).E0;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                j38.e().k(j38.d5, new Object[0]);
                return;
            case 26:
                ib7 ib7Var = (ib7) this.b;
                Runnable runnable3 = (Runnable) this.c;
                ib7Var.getClass();
                runnable3.run();
                return;
            case 27:
                ib7 ib7Var2 = (ib7) this.b;
                px8 px8Var = (px8) this.c;
                ac7 ac7Var = ib7Var2.h;
                ib7Var2.t = px8Var;
                nd4 nd4Var = new nd4(ib7Var2, px8Var);
                px8Var.y(nd4Var);
                ib7Var2.u = nd4Var;
                try {
                    ac7Var.l.p(0, px8Var);
                } catch (RemoteException e7) {
                    j3e.e("MediaSessionImpl", "Exception in using media1 API", e7);
                }
                ((qa7) ac7Var.p.b).a.setActive(true);
                ib7Var2.s = new lx8(px8Var.U(), 0, px8Var.R0(), px8Var.Q0(), px8Var.Q0(), 0, px8Var.j(), px8Var.x0(), px8Var.F0(), px8Var.B(), px8Var.T0(), 0, px8Var.m0(18) ? px8Var.g0() : a77.M, px8Var.m0(22) ? px8Var.D() : 1.0f, 1.0f, px8Var.m0(21) ? px8Var.F() : e20.i, 0, px8Var.m0(28) ? px8Var.h0() : p93.d, px8Var.H(), px8Var.m0(23) ? px8Var.l() : 0, px8Var.m0(23) && px8Var.z0(), px8Var.s(), 1, px8Var.v0(), px8Var.h(), px8Var.g(), px8Var.f(), px8Var.U0(), px8Var.O0(), px8Var.X(), px8Var.x(), px8Var.m0(30) ? px8Var.f0() : cnc.b, px8Var.G0());
                ib7Var2.f(px8Var.q());
                return;
            case 28:
                q06 q06Var = (q06) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    ctaVar = (cta) q06Var.a;
                    alf.l(ctaVar, "SessionResult must not be null");
                } catch (InterruptedException e8) {
                    e = e8;
                    j3e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    ctaVar = new cta(-1);
                } catch (CancellationException e9) {
                    j3e.h("MediaSessionLegacyStub", "Custom command cancelled", e9);
                    ctaVar = new cta(1);
                } catch (ExecutionException e10) {
                    e = e10;
                    j3e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    ctaVar = new cta(-1);
                }
                resultReceiver.send(ctaVar.a, ctaVar.b);
                return;
            default:
                ((ny2) this.b).accept((jd7) this.c);
                return;
        }
    }

    public /* synthetic */ kt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
