// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g31 implements zu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // zu3
    public final void a(zxa zxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ct0 ct0Var = (ct0) obj;
                ((i31) obj2).setInOutOffset(0.0f);
                if (!z) {
                    ct0Var.run();
                    break;
                }
                break;
            case 1:
                b32 b32Var = (b32) obj2;
                es0 es0Var = (es0) obj;
                if (b32Var.z2 == zxaVar) {
                    b32Var.H1.D(1.0f);
                    b32Var.I1.D(1.0f);
                    b32Var.H1.u();
                    b32Var.I1.u();
                    b32Var.d.invalidate();
                    es0Var.run();
                    break;
                }
                break;
            case 2:
                v32 v32Var = (v32) obj2;
                Runnable runnable = (Runnable) obj;
                if (zxaVar == v32Var.H) {
                    v32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = v32Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = v32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = v32Var.s;
                        v32Var.s = true;
                        v32Var.setOffsetY(f3);
                        v32Var.h = -1.0f;
                        v32Var.s = z2;
                    }
                    v32Var.n = -2.1474836E9f;
                    break;
                }
                break;
            case 3:
                ((w05) obj2).b(0.0f);
                ((wk4) obj).run();
                break;
            case 4:
                q68 q68Var = (q68) obj2;
                xm7 xm7Var = (xm7) obj;
                LinkedList linkedList = q68Var.V;
                q68Var.U = null;
                xm7Var.A = null;
                xm7Var.z();
                if (!z) {
                    xm7Var.f = 1.0f;
                    xm7Var.z();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        q68Var.W.poll();
                        break;
                    }
                }
                break;
            case 5:
                sfa sfaVar = (sfa) obj2;
                zxa zxaVar2 = (zxa) obj;
                if (!z) {
                    sfaVar.A.remove(zxaVar2);
                    zxaVar.d();
                    break;
                }
                break;
            default:
                qy1 qy1Var = (qy1) obj2;
                zxa zxaVar3 = (zxa) obj;
                if (!z) {
                    qy1Var.A.remove(zxaVar3);
                    zxaVar.d();
                    break;
                } else {
                    qy1Var.getClass();
                    break;
                }
        }
    }
}
