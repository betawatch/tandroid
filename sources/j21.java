// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j21 implements xt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // xt3
    public final void a(uua uuaVar, boolean z, float f, float f2) {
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
                if (j22Var.z2 == uuaVar) {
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
                if (uuaVar == d32Var.H) {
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
                ((ny4) obj2).b(0.0f);
                ((lj4) obj).run();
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
                yca ycaVar = (yca) obj2;
                uua uuaVar2 = (uua) obj;
                if (!z) {
                    ycaVar.z.remove(uuaVar2);
                    uuaVar.d();
                    break;
                }
                break;
            default:
                xx1 xx1Var = (xx1) obj2;
                uua uuaVar3 = (uua) obj;
                if (!z) {
                    xx1Var.z.remove(uuaVar3);
                    uuaVar.d();
                    break;
                } else {
                    xx1Var.getClass();
                    break;
                }
        }
    }
}
