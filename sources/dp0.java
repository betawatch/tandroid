// default package

import android.os.SystemClock;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dp0(mk7 mk7Var, bw0 bw0Var, no0 no0Var) {
        this.a = (byte) 3;
        this.b = mk7Var;
        this.c = bw0Var;
        this.d = no0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 4;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                nm.h3(new yh7(tL_error, (ubf) obj3, tLObject, (mk7) obj, (ubf) obj2, (byte) 3));
                break;
            case 1:
                nm.h3(new yh7(tL_error, (ubf) obj3, tLObject, (mk7) obj, (ubf) obj2, (byte) 2));
                break;
            case 2:
                rp0 rp0Var = (rp0) obj3;
                mk7 mk7Var = (mk7) obj;
                up0 up0Var = (up0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        mk7Var.d4((y1d) tLObject, false);
                        nm.h3(new qz(up0Var, (byte) 20));
                        break;
                    }
                } else {
                    nm.h3(new j20(rp0Var, tL_error, (byte) 13));
                    break;
                }
                break;
            case 3:
                nm.h3(new yh7(tLObject, (mk7) obj, (bw0) obj3, (no0) obj2, tL_error));
                break;
            case 4:
                nm.h3(new jg7((hq0) obj3, (CountDownLatch) obj2, tLObject, (zp0) obj, (byte) 11));
                break;
            case 5:
                nm.h3(new jg7((hq0) obj3, (CountDownLatch) obj2, tLObject, (zp0) obj, (byte) 10));
                break;
            case 6:
                nm.h3(new jg7((w61) obj3, tLObject, (dz0) obj2, (hv0) obj, (byte) 14));
                break;
            case 7:
                nm.h3(new yh7(obj3, (Object) tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                nm.h3(new yh7((hx0) obj3, tLObject, (String[]) obj2, tL_error, (ze) obj));
                break;
            case 9:
                nm.h3(new jg7((j61) obj3, tLObject, (eub) obj2, (hx1) obj, (byte) 16));
                break;
            case 10:
                nm.h3(new yh7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 13));
                break;
            case 11:
                final ng1 ng1Var = (ng1) obj3;
                final ze zeVar = (ze) obj2;
                iqd iqdVar = (iqd) obj;
                ng1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            nm.h3(new jg7(ng1Var, zeVar, tL_error, iqdVar, (byte) 22));
                            break;
                        } else {
                            nm.h3(new Runnable() { // from class: cg1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b3;
                                    ze zeVar2 = zeVar;
                                    ng1 ng1Var2 = ng1Var;
                                    ng1Var2.getClass();
                                    switch (b5) {
                                        case 0:
                                            try {
                                                zeVar2.dismiss();
                                            } catch (Exception e) {
                                                ug4.g(e, true);
                                            }
                                            ng1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                zeVar2.dismiss();
                                            } catch (Exception e2) {
                                                ug4.g(e2, true);
                                            }
                                            ng1Var2.u0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        nm.h3(new Runnable() { // from class: cg1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                ze zeVar2 = zeVar;
                                ng1 ng1Var2 = ng1Var;
                                ng1Var2.getClass();
                                switch (b5) {
                                    case 0:
                                        try {
                                            zeVar2.dismiss();
                                        } catch (Exception e) {
                                            ug4.g(e, true);
                                        }
                                        ng1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            zeVar2.dismiss();
                                        } catch (Exception e2) {
                                            ug4.g(e2, true);
                                        }
                                        ng1Var2.u0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    nm.h3(new kw0(ng1Var, zeVar, (k2d) tLObject, (byte) 15));
                    break;
                }
                break;
            case 12:
                nm.h3(new jg7((hi1) obj3, (CountDownLatch) obj2, tLObject, (ei1) obj, (byte) 26));
                break;
            case 13:
                nm.h3(new jg7((hi1) obj3, (CountDownLatch) obj2, tLObject, (ei1) obj, (byte) 25));
                break;
            case 14:
                nm.h3(new yh7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 16));
                break;
            case 15:
                nm.h3(new jg7((yv1) obj3, (mr1) obj2, tLObject, (yv0) obj, (byte) 28));
                break;
            case 16:
                yv1 yv1Var = (yv1) obj3;
                xzd xzdVar = (xzd) obj;
                nm.h3(new wj0((ze[]) obj2, (byte) 3));
                if (tL_error != null) {
                    nm.h3(new ip1(yv1Var, tL_error, xzdVar, b3));
                    break;
                } else {
                    yv1Var.getMessagesController().d4((y1d) tLObject, false);
                    break;
                }
            case 17:
                yv1 yv1Var2 = (yv1) obj3;
                long[] jArr = (long[]) obj;
                nm.r((qp1) obj2);
                yv1Var2.A5.k.voiceTranscriptionRated = true;
                yv1Var2.getMessagesStorage().j2(dc7.E0(yv1Var2.A5.k), yv1Var2.A5.j1(), yv1Var2.A5.k);
                nm.i3(new so1(yv1Var2, (byte) 24), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                nm.h3(new yh7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 22));
                break;
            case 19:
                nm.h3(new ip1(obj3, obj2, obj, (byte) 23));
                break;
            case 20:
                nm.h3(new yh7(obj3, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                an3 an3Var = (an3) obj3;
                an3Var.getClass();
                nm.h3(new yh7((ax7) an3Var, (Object) tLObject, obj2, obj, tL_error, (byte) 27));
                break;
            case 22:
                nm.h3(new gk3((an3) obj3, (wrb) obj2, (LaunchActivity) obj, b3));
                break;
            case 23:
                nm.h3(new qp1((s44) obj3, (ze[]) obj2, tLObject, (j75) obj, false, (byte) 13));
                break;
            case 24:
                nm.h3(new qp1((o54) obj3, (f3e) obj2, tLObject, (Runnable) obj, false, (byte) 14));
                break;
            case 25:
                nm.h3(new oj4((em4) obj3, (ze) obj2, (sj7) obj, b2));
                break;
            case 26:
                nm.h3(new oj4(obj3, obj2, obj, (byte) 5));
                break;
            case 27:
                nm.h3(new j35(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 1));
                break;
            case 28:
                og5 og5Var = (og5) obj3;
                bxb bxbVar = (bxb) obj2;
                g8c g8cVar = (g8c) obj;
                if (tLObject == null) {
                    nm.h3(new va5(og5Var, tL_error, b2));
                    break;
                } else {
                    y1d y1dVar = (y1d) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < y1dVar.updates.size()) {
                            rvc rvcVar = y1dVar.updates.get(i);
                            if (rvcVar instanceof ayc) {
                                nm.h3(new qp1(og5Var, bxbVar, g8cVar, (ayc) rvcVar, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    mk7.w1(og5Var.m1.a).d4(y1dVar, false);
                    break;
                }
            default:
                nm.h3(new j35((og5) obj3, (ze) obj2, tLObject, (uae) obj, tL_error));
                break;
        }
    }

    public /* synthetic */ dp0(ubf ubfVar, mk7 mk7Var, ubf ubfVar2, byte b) {
        this.a = b;
        this.c = ubfVar;
        this.b = mk7Var;
        this.d = ubfVar2;
    }

    public /* synthetic */ dp0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
