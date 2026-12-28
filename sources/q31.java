// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q31 implements ew3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ew3
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nt0 nt0Var = (nt0) obj;
                ((s31) obj2).setInOutOffset(0.0f);
                if (!z) {
                    nt0Var.run();
                    break;
                }
                break;
            case 1:
                v22 v22Var = (v22) obj2;
                rs0 rs0Var = (rs0) obj;
                if (v22Var.C2 == xxaVar) {
                    v22Var.K1.D(1.0f);
                    v22Var.L1.D(1.0f);
                    v22Var.K1.u();
                    v22Var.L1.u();
                    v22Var.d.invalidate();
                    rs0Var.run();
                    break;
                }
                break;
            case 2:
                o32 o32Var = (o32) obj2;
                Runnable runnable = (Runnable) obj;
                if (xxaVar == o32Var.K) {
                    o32Var.K = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = o32Var.I;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = o32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = o32Var.s;
                        o32Var.s = true;
                        o32Var.setOffsetY(f3);
                        o32Var.h = -1.0f;
                        o32Var.s = z2;
                    }
                    o32Var.n = -2.1474836E9f;
                    break;
                }
                break;
            case 3:
                ((s25) obj2).b(0.0f);
                ((zk4) obj).run();
                break;
            case 4:
                a88 a88Var = (a88) obj2;
                wn7 wn7Var = (wn7) obj;
                LinkedList linkedList = a88Var.b0;
                a88Var.a0 = null;
                wn7Var.A = null;
                wn7Var.A();
                if (!z) {
                    wn7Var.f = 1.0f;
                    wn7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        a88Var.c0.poll();
                        break;
                    }
                }
                break;
            case 5:
                dga dgaVar = (dga) obj2;
                xxa xxaVar2 = (xxa) obj;
                if (!z) {
                    dgaVar.A.remove(xxaVar2);
                    xxaVar.d();
                    break;
                }
                break;
            default:
                ky1 ky1Var = (ky1) obj2;
                xxa xxaVar3 = (xxa) obj;
                if (!z) {
                    ky1Var.A.remove(xxaVar3);
                    xxaVar.d();
                    break;
                } else {
                    ky1Var.getClass();
                    break;
                }
        }
    }
}
