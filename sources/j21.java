// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j21 implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // yt3
    public final void a(tua tuaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gs0 gs0Var = (gs0) obj;
                ((l21) obj2).setInOutOffset(0.0f);
                if (!z) {
                    gs0Var.run();
                    break;
                }
                break;
            case 1:
                j22 j22Var = (j22) obj2;
                gr0 gr0Var = (gr0) obj;
                if (j22Var.z2 == tuaVar) {
                    j22Var.H1.E(1.0f);
                    j22Var.I1.E(1.0f);
                    j22Var.H1.t();
                    j22Var.I1.t();
                    j22Var.d.invalidate();
                    gr0Var.run();
                    break;
                }
                break;
            case 2:
                d32 d32Var = (d32) obj2;
                Runnable runnable = (Runnable) obj;
                if (tuaVar == d32Var.H) {
                    d32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = d32Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = d32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = d32Var.s;
                        d32Var.s = true;
                        d32Var.setOffsetY(f3);
                        d32Var.h = -1.0f;
                        d32Var.s = z2;
                    }
                    d32Var.n = -2.1474836E9f;
                    break;
                }
                break;
            case 3:
                ((oy4) obj2).b(0.0f);
                ((ql4) obj).run();
                break;
            case 4:
                o38 o38Var = (o38) obj2;
                tk7 tk7Var = (tk7) obj;
                LinkedList linkedList = o38Var.V;
                o38Var.U = null;
                tk7Var.C = null;
                tk7Var.x();
                if (!z) {
                    tk7Var.h = 1.0f;
                    tk7Var.x();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        o38Var.W.poll();
                        break;
                    }
                }
                break;
            case 5:
                xca xcaVar = (xca) obj2;
                tua tuaVar2 = (tua) obj;
                if (!z) {
                    xcaVar.z.remove(tuaVar2);
                    tuaVar.d();
                    break;
                }
                break;
            default:
                xx1 xx1Var = (xx1) obj2;
                tua tuaVar3 = (tua) obj;
                if (!z) {
                    xx1Var.z.remove(tuaVar3);
                    tuaVar.d();
                    break;
                } else {
                    xx1Var.getClass();
                    break;
                }
        }
    }
}
