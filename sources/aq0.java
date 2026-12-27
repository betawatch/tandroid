// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ aq0(kq7 kq7Var, bx0 bx0Var, jp0 jp0Var) {
        this.a = (byte) 3;
        this.b = kq7Var;
        this.c = bx0Var;
        this.d = jp0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 4;
        final byte b4 = 1;
        final byte b5 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                an.h3(new yn7(tL_error, (qhe) obj3, tLObject, (kq7) obj, (qhe) obj2, (byte) 3));
                break;
            case 1:
                an.h3(new yn7(tL_error, (qhe) obj3, tLObject, (kq7) obj, (qhe) obj2, (byte) 2));
                break;
            case 2:
                oq0 oq0Var = (oq0) obj3;
                kq7 kq7Var = (kq7) obj;
                rq0 rq0Var = (rq0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        kq7Var.f4((TLRPC.Updates) tLObject, false);
                        an.h3(new f00(rq0Var, (byte) 20));
                        break;
                    }
                } else {
                    an.h3(new y20(oq0Var, tL_error, (byte) 13));
                    break;
                }
                break;
            case 3:
                an.h3(new yn7(tLObject, (kq7) obj, (bx0) obj3, (jp0) obj2, tL_error));
                break;
            case 4:
                an.h3(new dm7((fr0) obj3, (CountDownLatch) obj2, tLObject, (wq0) obj, (byte) 11));
                break;
            case 5:
                an.h3(new dm7((fr0) obj3, (CountDownLatch) obj2, tLObject, (wq0) obj, (byte) 10));
                break;
            case 6:
                an.h3(new dm7((z71) obj3, tLObject, (d01) obj2, (hw0) obj, (byte) 14));
                break;
            case 7:
                an.h3(new yn7(obj3, (Object) tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                an.h3(new yn7((hy0) obj3, tLObject, (String[]) obj2, tL_error, (df) obj));
                break;
            case 9:
                an.h3(new dm7((l71) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (bz1) obj, (byte) 16));
                break;
            case 10:
                final uh1 uh1Var = (uh1) obj3;
                final df dfVar = (df) obj2;
                ivc ivcVar = (ivc) obj;
                uh1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            an.h3(new dm7(uh1Var, dfVar, tL_error, ivcVar, (byte) 22));
                            break;
                        } else {
                            an.h3(new Runnable() { // from class: jh1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    df dfVar2 = dfVar;
                                    uh1 uh1Var2 = uh1Var;
                                    uh1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                dfVar2.dismiss();
                                            } catch (Exception e) {
                                                mk4.g(e, true);
                                            }
                                            uh1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                dfVar2.dismiss();
                                            } catch (Exception e2) {
                                                mk4.g(e2, true);
                                            }
                                            uh1Var2.u0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        an.h3(new Runnable() { // from class: jh1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                df dfVar2 = dfVar;
                                uh1 uh1Var2 = uh1Var;
                                uh1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            dfVar2.dismiss();
                                        } catch (Exception e) {
                                            mk4.g(e, true);
                                        }
                                        uh1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            dfVar2.dismiss();
                                        } catch (Exception e2) {
                                            mk4.g(e2, true);
                                        }
                                        uh1Var2.u0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    an.h3(new fy0(uh1Var, dfVar, (TLRPC.User) tLObject, (byte) 14));
                    break;
                }
            case 11:
                an.h3(new yn7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 13));
                break;
            case 12:
                an.h3(new dm7((rj1) obj3, (CountDownLatch) obj2, tLObject, (oj1) obj, (byte) 26));
                break;
            case 13:
                an.h3(new dm7((rj1) obj3, (CountDownLatch) obj2, tLObject, (oj1) obj, (byte) 25));
                break;
            case 14:
                an.h3(new yn7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 16));
                break;
            case 15:
                an.h3(new dm7((rx1) obj3, (ws1) obj2, tLObject, (yw0) obj, (byte) 28));
                break;
            case 16:
                rx1 rx1Var = (rx1) obj3;
                a5d a5dVar = (a5d) obj;
                an.h3(new pk0((df[]) obj2, b2));
                if (tL_error != null) {
                    an.h3(new dr1(rx1Var, tL_error, a5dVar, b5));
                    break;
                } else {
                    rx1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                rx1 rx1Var2 = (rx1) obj3;
                long[] jArr = (long[]) obj;
                an.r((xq1) obj2);
                rx1Var2.A5.k.voiceTranscriptionRated = true;
                rx1Var2.getMessagesStorage().i2(vh7.E0(rx1Var2.A5.k), rx1Var2.A5.i1(), rx1Var2.A5.k);
                an.i3(new bq1(rx1Var2, (byte) 24), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                an.h3(new yn7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 22));
                break;
            case 19:
                an.h3(new dr1((lk2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 22));
                break;
            case 20:
                an.h3(new yn7(obj3, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                zp3 zp3Var = (zp3) obj3;
                zp3Var.getClass();
                an.h3(new yn7((a38) zp3Var, (Object) tLObject, obj2, obj, tL_error, (byte) 27));
                break;
            case 22:
                an.h3(new dn3((zp3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                an.h3(new xq1((g84) obj3, (df[]) obj2, tLObject, (mgf) obj, (byte) 13));
                break;
            case 24:
                an.h3(new xq1((d94) obj3, (k8d) obj2, tLObject, (Runnable) obj, (byte) 14));
                break;
            case 25:
                an.h3(new jn4((xp4) obj3, (df) obj2, (qp7) obj, b2));
                break;
            case 26:
                an.h3(new jn4((hw4) obj3, (e) obj2, (ArrayList) obj, b3));
                break;
            case 27:
                an.h3(new j75(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 1));
                break;
            case 28:
                pl5 pl5Var = (pl5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    an.h3(new xe5(pl5Var, tL_error, b3));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            x9c x9cVar = updates.updates.get(i);
                            if (x9cVar instanceof fcc) {
                                an.h3(new xq1(pl5Var, chat, inputPeer, (fcc) x9cVar, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    kq7.w1(pl5Var.m1.a).f4(updates, false);
                    break;
                }
            default:
                an.h3(new j75((pl5) obj3, (df) obj2, tLObject, (zfd) obj, tL_error));
                break;
        }
    }

    public /* synthetic */ aq0(qhe qheVar, kq7 kq7Var, qhe qheVar2, byte b) {
        this.a = b;
        this.c = qheVar;
        this.b = kq7Var;
        this.d = qheVar2;
    }

    public /* synthetic */ aq0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
