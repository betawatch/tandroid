// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dp0(gj7 gj7Var, bw0 bw0Var, no0 no0Var) {
        this.a = (byte) 3;
        this.b = gj7Var;
        this.c = bw0Var;
        this.d = no0Var;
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
                nm.h3(new sg7(tL_error, (d8f) obj3, tLObject, (gj7) obj, (d8f) obj2, (byte) 3));
                break;
            case 1:
                nm.h3(new sg7(tL_error, (d8f) obj3, tLObject, (gj7) obj, (d8f) obj2, (byte) 2));
                break;
            case 2:
                rp0 rp0Var = (rp0) obj3;
                gj7 gj7Var = (gj7) obj;
                up0 up0Var = (up0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        gj7Var.f4((ezc) tLObject, false);
                        nm.h3(new qz(up0Var, (byte) 20));
                        break;
                    }
                } else {
                    nm.h3(new j20(rp0Var, tL_error, (byte) 13));
                    break;
                }
                break;
            case 3:
                nm.h3(new sg7(tLObject, (gj7) obj, (bw0) obj3, (no0) obj2, tL_error));
                break;
            case 4:
                nm.h3(new cf7((hq0) obj3, (CountDownLatch) obj2, tLObject, (zp0) obj, (byte) 11));
                break;
            case 5:
                nm.h3(new cf7((hq0) obj3, (CountDownLatch) obj2, tLObject, (zp0) obj, (byte) 10));
                break;
            case 6:
                nm.h3(new cf7((v61) obj3, tLObject, (dz0) obj2, (hv0) obj, (byte) 14));
                break;
            case 7:
                nm.h3(new sg7(obj3, (Object) tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                nm.h3(new sg7((hx0) obj3, tLObject, (String[]) obj2, tL_error, (ze) obj));
                break;
            case 9:
                nm.h3(new cf7((i61) obj3, tLObject, (wrb) obj2, (hx1) obj, (byte) 16));
                break;
            case 10:
                nm.h3(new sg7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 13));
                break;
            case 11:
                final mg1 mg1Var = (mg1) obj3;
                final ze zeVar = (ze) obj2;
                nnd nndVar = (nnd) obj;
                mg1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            nm.h3(new cf7(mg1Var, zeVar, tL_error, nndVar, (byte) 22));
                            break;
                        } else {
                            nm.h3(new Runnable() { // from class: bg1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    ze zeVar2 = zeVar;
                                    mg1 mg1Var2 = mg1Var;
                                    mg1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                zeVar2.dismiss();
                                            } catch (Exception e) {
                                                tg4.g(e, true);
                                            }
                                            mg1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                zeVar2.dismiss();
                                            } catch (Exception e2) {
                                                tg4.g(e2, true);
                                            }
                                            mg1Var2.u0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        nm.h3(new Runnable() { // from class: bg1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                ze zeVar2 = zeVar;
                                mg1 mg1Var2 = mg1Var;
                                mg1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            zeVar2.dismiss();
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                        mg1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            zeVar2.dismiss();
                                        } catch (Exception e2) {
                                            tg4.g(e2, true);
                                        }
                                        mg1Var2.u0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    nm.h3(new fx0(mg1Var, zeVar, (qzc) tLObject, (byte) 14));
                    break;
                }
            case 12:
                nm.h3(new cf7((gi1) obj3, (CountDownLatch) obj2, tLObject, (di1) obj, (byte) 26));
                break;
            case 13:
                nm.h3(new cf7((gi1) obj3, (CountDownLatch) obj2, tLObject, (di1) obj, (byte) 25));
                break;
            case 14:
                nm.h3(new sg7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 16));
                break;
            case 15:
                nm.h3(new cf7((yv1) obj3, (kr1) obj2, tLObject, (yv0) obj, (byte) 28));
                break;
            case 16:
                yv1 yv1Var = (yv1) obj3;
                cxd cxdVar = (cxd) obj;
                nm.h3(new wj0((ze[]) obj2, b2));
                if (tL_error != null) {
                    nm.h3(new up1(yv1Var, tL_error, cxdVar, b5));
                    break;
                } else {
                    yv1Var.getMessagesController().f4((ezc) tLObject, false);
                    break;
                }
            case 17:
                yv1 yv1Var2 = (yv1) obj3;
                long[] jArr = (long[]) obj;
                nm.r((mp1) obj2);
                yv1Var2.A5.k.voiceTranscriptionRated = true;
                yv1Var2.getMessagesStorage().i2(xa7.E0(yv1Var2.A5.k), yv1Var2.A5.j1(), yv1Var2.A5.k);
                nm.i3(new qo1(yv1Var2, (byte) 24), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                nm.h3(new sg7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 22));
                break;
            case 19:
                nm.h3(new up1((yh2) obj3, (pxb) obj2, (vrb) obj, (byte) 22));
                break;
            case 20:
                nm.h3(new sg7(obj3, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                zm3 zm3Var = (zm3) obj3;
                zm3Var.getClass();
                nm.h3(new sg7((uv7) zm3Var, (Object) tLObject, obj2, obj, tL_error, (byte) 27));
                break;
            case 22:
                nm.h3(new fk3((zm3) obj3, (ppb) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                nm.h3(new mp1((r44) obj3, (ze[]) obj2, tLObject, (i75) obj, (byte) 13));
                break;
            case 24:
                nm.h3(new mp1((n54) obj3, (i0e) obj2, tLObject, (Runnable) obj, (byte) 14));
                break;
            case 25:
                nm.h3(new rj4((dm4) obj3, (ze) obj2, (ni7) obj, b2));
                break;
            case 26:
                nm.h3(new rj4((is4) obj3, (e) obj2, (ArrayList) obj, b3));
                break;
            case 27:
                nm.h3(new i35(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 1));
                break;
            case 28:
                mg5 mg5Var = (mg5) obj3;
                tub tubVar = (tub) obj2;
                p5c p5cVar = (p5c) obj;
                if (tLObject == null) {
                    nm.h3(new va5(mg5Var, tL_error, b3));
                    break;
                } else {
                    ezc ezcVar = (ezc) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < ezcVar.updates.size()) {
                            zsc zscVar = ezcVar.updates.get(i);
                            if (zscVar instanceof hvc) {
                                nm.h3(new mp1(mg5Var, tubVar, p5cVar, (hvc) zscVar, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    gj7.w1(mg5Var.m1.a).f4(ezcVar, false);
                    break;
                }
            default:
                nm.h3(new i35((mg5) obj3, (ze) obj2, tLObject, (x7e) obj, tL_error));
                break;
        }
    }

    public /* synthetic */ dp0(d8f d8fVar, gj7 gj7Var, d8f d8fVar2, byte b) {
        this.a = b;
        this.c = d8fVar;
        this.b = gj7Var;
        this.d = d8fVar2;
    }

    public /* synthetic */ dp0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
