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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ht6(ta7 ta7Var, s97 s97Var, Runnable runnable) {
        this.a = (byte) 25;
        this.b = ta7Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        jn7 jn7Var;
        long U;
        long S;
        float f;
        float f2;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        csa csaVar;
        byte b = 3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                nt6 nt6Var = (nt6) this.b;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) this.c;
                i = ((e) nt6Var.U).currentAccount;
                cq7 w1 = cq7.w1(i);
                if (fileLocation != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(mk4.B(4));
                    sb.append("/");
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    w1.L2 = bxb.j(sb, fileLocation.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    break;
                }
                break;
            case 1:
                ot6 ot6Var = (ot6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                bv6 bv6Var = ot6Var.K;
                bv6Var.O1(false, true);
                if (tL_error == null) {
                    if (ot6Var.r != null && ot6Var.s != null && ot6Var.w != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("phoneFormated", ot6Var.r);
                        bundle.putString("phoneHash", ot6Var.s);
                        bundle.putString("code", ot6Var.w);
                        bv6Var.a2(5, true, bundle, false);
                        break;
                    } else {
                        bv6Var.a2(0, true, null, true);
                        break;
                    }
                } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131745676, "ResetAccountCancelledAlert"));
                    break;
                } else {
                    bv6Var.P1(uo6.M0(2131745632, null), tL_error.text);
                    break;
                }
                break;
            case 2:
                ((fu6) this.b).y0.S1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                break;
            case 3:
                ((fu6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                break;
            case 4:
                fu6 fu6Var = (fu6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = uo6.M0(2131752522, null);
                alertDialog$Builder.a.X = uo6.a0("CancelLinkSuccess", null, 2131752523, bxb.k(new StringBuilder("+"), fu6Var.b, an8.g()));
                alertDialog$Builder.j(uo6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new bu6(fu6Var, b));
                alertDialog$Builder.o();
                break;
            case 5:
                fu6 fu6Var2 = (fu6) this.b;
                Runnable runnable = (Runnable) this.c;
                po2 po2Var = fu6Var2.f;
                int i2 = 0;
                while (true) {
                    cp2[] cp2VarArr = po2Var.f;
                    if (i2 >= cp2VarArr.length) {
                        runnable.run();
                        po2Var.e = false;
                        break;
                    } else {
                        cp2VarArr[i2].E(0.0f);
                        i2++;
                    }
                }
            case 6:
                ((jq3) this.b).a((String) this.c);
                break;
            case 7:
                av6 av6Var = (av6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                bv6 bv6Var2 = av6Var.m0;
                SharedPreferences g1 = cq7.g1();
                if (g1.getBoolean("firstloginshow", true) || bv6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    g1.edit().putBoolean("firstloginshow", false).commit();
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bv6Var2.getParentActivity());
                    int i3 = d7c.F5;
                    alertDialog$Builder2.l(R.raw.incoming_calls, 46, d7c.v0(null, i3, false), null);
                    alertDialog$Builder2.m(i3, null);
                    alertDialog$Builder2.j(uo6.M0(2131751694, "Continue"), null);
                    String M0 = uo6.M0(2131754231, "AllowFillNumber");
                    ef efVar = alertDialog$Builder2.a;
                    efVar.X = M0;
                    bv6Var2.n = bv6Var2.showDialog(efVar, true, null);
                    bv6Var2.g0 = true;
                    break;
                } else {
                    bv6Var2.i0++;
                    try {
                        bv6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        break;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        bv6Var2.V1();
                        return;
                    }
                }
                break;
            case 8:
                av6 av6Var2 = (av6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (av6Var2.o()) {
                    ef efVar2 = new ef(3, null, av6Var2.getContext());
                    efVar2.setOnCancelListener(new yu0(cancellationTokenSource, (byte) 12));
                    efVar2.show();
                    av6Var2.h0 = efVar2;
                    break;
                }
                break;
            case 9:
                ((ev6) this.b).h0((ef) this.c);
                break;
            case 10:
                nx6 nx6Var = (nx6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                nx6Var.g0 = false;
                if (tL_error2 == null) {
                    fx6 s0 = nx6Var.s0();
                    nx6Var.n0.clear();
                    nx6Var.v0(s0);
                    break;
                }
                break;
            case 11:
                ex6 ex6Var = (ex6) this.b;
                TLObject tLObject = (TLObject) this.c;
                nx6 nx6Var2 = ex6Var.a;
                fx6 s02 = nx6Var2.s0();
                nx6Var2.m0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = nx6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    nx6Var2.getMessagesStorage().A1(nx6Var2.d.invitesCount, nx6Var2.n);
                }
                nx6Var2.v0(s02);
                break;
            case 12:
                qz6 qz6Var = (qz6) this.b;
                if (!((boolean[]) this.c)[0] && (jn7Var = qz6Var.U) != null) {
                    jn7Var.run();
                }
                qz6Var.U = null;
                break;
            case 13:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i4 = mediaController.o0 + 1;
                    mediaController.o0 = i4;
                    a1d a1dVar = mediaController.n0;
                    if (a1dVar != null) {
                        a1dVar.l0();
                    }
                    a1d a1dVar2 = new a1d(false, false);
                    mediaController.n0 = a1dVar2;
                    a1dVar2.N = new re((Object) mediaController, i4, (byte) 8);
                    a1dVar2.i0(Uri.fromFile(file), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    a1d a1dVar3 = mediaController.n0;
                    if (a1dVar3 != null) {
                        a1dVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 14:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                mk4.I(k5Var.a).a0(tL_document, null, 1, 1);
                break;
            case 15:
                ef efVar3 = (ef) this.b;
                Float f3 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    efVar3.o((int) (f3.floatValue() * 100.0f));
                    break;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
            case 16:
                MediaController mediaController2 = (MediaController) this.b;
                qh7 qh7Var = (qh7) this.c;
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                mediaController2.P(qh7Var, true);
                break;
            case 17:
                e33 e33Var = (e33) this.b;
                qh7 qh7Var2 = (qh7) this.c;
                MediaController mediaController3 = (MediaController) e33Var.c;
                a1d a1dVar4 = mediaController3.m0;
                if ((a1dVar4 != null || mediaController3.I0 != null) && !mediaController3.k0) {
                    try {
                        a1d a1dVar5 = mediaController3.I0;
                        if (a1dVar5 != null) {
                            U = a1dVar5.U();
                            S = ((MediaController) e33Var.c).I0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = U;
                                f2 = ((MediaController) e33Var.c).I0.J() / f4;
                                f = S / f4;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = a1dVar4.U();
                            S = ((MediaController) e33Var.c).m0.S();
                            float f5 = U >= 0 ? S / U : 0.0f;
                            float J = ((MediaController) e33Var.c).m0.J() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) e33Var.c).x0 == 0.0f) {
                                f = f5;
                                f2 = J;
                            }
                        }
                        MediaController mediaController4 = (MediaController) e33Var.c;
                        qh7Var2.j0 = (int) (U / 1000);
                        qh7Var2.b0 = f;
                        qh7Var2.i0 = (int) (S / 1000);
                        qh7Var2.e0 = S;
                        qh7Var2.f0 = U;
                        qh7Var2.g0 = f2;
                        if (f >= 0.0f && mediaController4.r0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) e33Var.c;
                            if (elapsedRealtime - mediaController5.s0 >= 1000) {
                                String str = mediaController5.r0;
                                mediaController5.s0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new z07(str, f, (byte) 0));
                            }
                        }
                        v28.f(qh7Var2.K1).k(v28.g2, Integer.valueOf(qh7Var2.i1()), Float.valueOf(f));
                        break;
                    } catch (Exception e4) {
                        rk4.g(e4, true);
                        return;
                    }
                }
                break;
            case 18:
                h17 h17Var = (h17) this.b;
                qh7 qh7Var3 = (qh7) this.c;
                TLRPC.Document I0 = qh7Var3.I0();
                TLRPC.Document document = qh7Var3.n3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    h17Var.d.put(mk4.t(null, I0), qh7Var3);
                    mk4.I(h17Var.a.a).a0(I0, qh7Var3, 3, qh7.f6(qh7Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 19:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable2 != null) {
                    cn.g3(runnable2);
                    break;
                }
                break;
            case 20:
                boolean[] zArr = (boolean[]) this.b;
                z37 z37Var = (z37) this.c;
                if (!zArr[0]) {
                    z37Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 21:
                i57 i57Var = (i57) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = i57Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        i57Var.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        cn.g3(new e27(i57Var, tL_messages_stickerSet, b2));
                        break;
                    }
                } catch (Throwable th) {
                    rk4.g(th, true);
                    return;
                }
                break;
            case 22:
                i57 i57Var2 = (i57) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    i57Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    i57Var2.getMessagesStorage().b.beginTransaction();
                    i57Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = i57Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i5 = 0; i5 < tL_contacts_topPeers.categories.size(); i5++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i5);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i6 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i7 = 0; i7 < tL_topPeerCategoryPeers.peers.size(); i7++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i7);
                            executeFast.requery();
                            executeFast.bindLong(1, qh7.F1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i6);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    i57Var2.getMessagesStorage().b.commitTransaction();
                    cn.g3(new i27(i57Var2, (byte) 6));
                    break;
                } catch (Exception e5) {
                    rk4.g(e5, true);
                    return;
                }
            case 23:
                d25 d25Var = (d25) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = ((i57) d25Var.c).E0;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                break;
            case 24:
                ks ksVar = (ks) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = ((i57) ksVar.d).E0;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                v28.e().k(v28.d5, new Object[0]);
                break;
            case 25:
                ta7 ta7Var = (ta7) this.b;
                Runnable runnable3 = (Runnable) this.c;
                ta7Var.getClass();
                runnable3.run();
                break;
            case 26:
                ta7 ta7Var2 = (ta7) this.b;
                pw8 pw8Var = (pw8) this.c;
                lb7 lb7Var = ta7Var2.h;
                ta7Var2.t = pw8Var;
                ld4 ld4Var = new ld4(ta7Var2, pw8Var);
                pw8Var.y(ld4Var);
                ta7Var2.u = ld4Var;
                try {
                    lb7Var.l.p(0, pw8Var);
                } catch (RemoteException e6) {
                    b2e.e("MediaSessionImpl", "Exception in using media1 API", e6);
                }
                ((ba7) lb7Var.p.b).a.setActive(true);
                ta7Var2.s = new lw8(pw8Var.U(), 0, pw8Var.R0(), pw8Var.Q0(), pw8Var.Q0(), 0, pw8Var.j(), pw8Var.x0(), pw8Var.F0(), pw8Var.B(), pw8Var.T0(), 0, pw8Var.m0(18) ? pw8Var.g0() : l67.M, pw8Var.m0(22) ? pw8Var.D() : 1.0f, 1.0f, pw8Var.m0(21) ? pw8Var.F() : e20.i, 0, pw8Var.m0(28) ? pw8Var.h0() : n93.d, pw8Var.H(), pw8Var.m0(23) ? pw8Var.l() : 0, pw8Var.m0(23) && pw8Var.z0(), pw8Var.s(), 1, pw8Var.v0(), pw8Var.h(), pw8Var.g(), pw8Var.f(), pw8Var.U0(), pw8Var.O0(), pw8Var.X(), pw8Var.x(), pw8Var.m0(30) ? pw8Var.f0() : tlc.b, pw8Var.G0());
                ta7Var2.f(pw8Var.q());
                break;
            case 27:
                m06 m06Var = (m06) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    csaVar = (csa) m06Var.a;
                    tjf.l(csaVar, "SessionResult must not be null");
                } catch (InterruptedException e7) {
                    e = e7;
                    b2e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    csaVar = new csa(-1);
                } catch (CancellationException e8) {
                    b2e.h("MediaSessionLegacyStub", "Custom command cancelled", e8);
                    csaVar = new csa(1);
                } catch (ExecutionException e9) {
                    e = e9;
                    b2e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    csaVar = new csa(-1);
                }
                resultReceiver.send(csaVar.a, csaVar.b);
                break;
            case 28:
                ((ly2) this.b).accept((uc7) this.c);
                break;
            default:
                r22 r22Var = (r22) this.b;
                n7 n7Var = (n7) this.c;
                r22Var.r0(true);
                n7Var.requestFocus();
                cn.g3(new y56(n7Var, b));
                break;
        }
    }

    public /* synthetic */ ht6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
