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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ aq0(wp7 wp7Var, bx0 bx0Var, jp0 jp0Var) {
        this.a = (byte) 3;
        this.b = wp7Var;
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
                an.h3(new jn7(tL_error, (ege) obj3, tLObject, (wp7) obj, (ege) obj2, (byte) 3));
                break;
            case 1:
                an.h3(new jn7(tL_error, (ege) obj3, tLObject, (wp7) obj, (ege) obj2, (byte) 2));
                break;
            case 2:
                oq0 oq0Var = (oq0) obj3;
                wp7 wp7Var = (wp7) obj;
                rq0 rq0Var = (rq0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        wp7Var.f4((TLRPC.Updates) tLObject, false);
                        an.h3(new f00(rq0Var, (byte) 20));
                        break;
                    }
                } else {
                    an.h3(new y20(oq0Var, tL_error, (byte) 13));
                    break;
                }
                break;
            case 3:
                an.h3(new jn7(tLObject, (wp7) obj, (bx0) obj3, (jp0) obj2, tL_error));
                break;
            case 4:
                an.h3(new ol7((fr0) obj3, (CountDownLatch) obj2, tLObject, (wq0) obj, (byte) 11));
                break;
            case 5:
                an.h3(new ol7((fr0) obj3, (CountDownLatch) obj2, tLObject, (wq0) obj, (byte) 10));
                break;
            case 6:
                an.h3(new ol7((y71) obj3, tLObject, (d01) obj2, (hw0) obj, (byte) 14));
                break;
            case 7:
                an.h3(new jn7(obj3, (Object) tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                an.h3(new jn7((hy0) obj3, tLObject, (String[]) obj2, tL_error, (df) obj));
                break;
            case 9:
                an.h3(new ol7((k71) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (az1) obj, (byte) 16));
                break;
            case 10:
                final th1 th1Var = (th1) obj3;
                final df dfVar = (df) obj2;
                auc aucVar = (auc) obj;
                th1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            an.h3(new ol7(th1Var, dfVar, tL_error, aucVar, (byte) 22));
                            break;
                        } else {
                            an.h3(new Runnable() { // from class: ih1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    df dfVar2 = dfVar;
                                    th1 th1Var2 = th1Var;
                                    th1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                dfVar2.dismiss();
                                            } catch (Exception e) {
                                                lk4.g(e, true);
                                            }
                                            th1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                dfVar2.dismiss();
                                            } catch (Exception e2) {
                                                lk4.g(e2, true);
                                            }
                                            th1Var2.u0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        an.h3(new Runnable() { // from class: ih1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                df dfVar2 = dfVar;
                                th1 th1Var2 = th1Var;
                                th1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            dfVar2.dismiss();
                                        } catch (Exception e) {
                                            lk4.g(e, true);
                                        }
                                        th1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            dfVar2.dismiss();
                                        } catch (Exception e2) {
                                            lk4.g(e2, true);
                                        }
                                        th1Var2.u0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    an.h3(new fy0(th1Var, dfVar, (TLRPC.User) tLObject, (byte) 14));
                    break;
                }
            case 11:
                an.h3(new jn7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 13));
                break;
            case 12:
                an.h3(new ol7((qj1) obj3, (CountDownLatch) obj2, tLObject, (nj1) obj, (byte) 26));
                break;
            case 13:
                an.h3(new ol7((qj1) obj3, (CountDownLatch) obj2, tLObject, (nj1) obj, (byte) 25));
                break;
            case 14:
                an.h3(new jn7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 16));
                break;
            case 15:
                an.h3(new ol7((qx1) obj3, (vs1) obj2, tLObject, (yw0) obj, (byte) 28));
                break;
            case 16:
                qx1 qx1Var = (qx1) obj3;
                s3d s3dVar = (s3d) obj;
                an.h3(new pk0((df[]) obj2, b2));
                if (tL_error != null) {
                    an.h3(new cr1(qx1Var, tL_error, s3dVar, b5));
                    break;
                } else {
                    qx1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                qx1 qx1Var2 = (qx1) obj3;
                long[] jArr = (long[]) obj;
                an.r((wq1) obj2);
                qx1Var2.A5.k.voiceTranscriptionRated = true;
                qx1Var2.getMessagesStorage().i2(hh7.E0(qx1Var2.A5.k), qx1Var2.A5.i1(), qx1Var2.A5.k);
                an.i3(new aq1(qx1Var2, (byte) 24), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                an.h3(new jn7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 22));
                break;
            case 19:
                an.h3(new cr1((kk2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 22));
                break;
            case 20:
                an.h3(new jn7(obj3, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                yp3 yp3Var = (yp3) obj3;
                yp3Var.getClass();
                an.h3(new jn7((m28) yp3Var, (Object) tLObject, obj2, obj, tL_error, (byte) 27));
                break;
            case 22:
                an.h3(new cn3((yp3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                an.h3(new wq1((f84) obj3, (df[]) obj2, tLObject, (xef) obj, (byte) 13));
                break;
            case 24:
                an.h3(new wq1((c94) obj3, (a7d) obj2, tLObject, (Runnable) obj, (byte) 14));
                break;
            case 25:
                an.h3(new in4((wp4) obj3, (df) obj2, (cp7) obj, b2));
                break;
            case 26:
                an.h3(new in4((gw4) obj3, (e) obj2, (ArrayList) obj, b3));
                break;
            case 27:
                an.h3(new i75(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 1));
                break;
            case 28:
                nl5 nl5Var = (nl5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    an.h3(new xe5(nl5Var, tL_error, b3));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            p8c p8cVar = updates.updates.get(i);
                            if (p8cVar instanceof xac) {
                                an.h3(new wq1(nl5Var, chat, inputPeer, (xac) p8cVar, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    wp7.w1(nl5Var.m1.a).f4(updates, false);
                    break;
                }
            default:
                an.h3(new i75((nl5) obj3, (df) obj2, tLObject, (ped) obj, tL_error));
                break;
        }
    }

    public /* synthetic */ aq0(ege egeVar, wp7 wp7Var, ege egeVar2, byte b) {
        this.a = b;
        this.c = egeVar;
        this.b = wp7Var;
        this.d = egeVar2;
    }

    public /* synthetic */ aq0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
