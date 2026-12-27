// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s41 implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s41(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fz3
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                lu0 lu0Var = (lu0) obj;
                ((u41) obj2).setInOutOffset(0.0f);
                if (!z) {
                    lu0Var.run();
                    break;
                }
                break;
            case 1:
                t42 t42Var = (t42) obj2;
                pt0 pt0Var = (pt0) obj;
                if (t42Var.C2 == z8bVar) {
                    t42Var.K1.D(1.0f);
                    t42Var.L1.D(1.0f);
                    t42Var.K1.u();
                    t42Var.L1.u();
                    t42Var.d.invalidate();
                    pt0Var.run();
                    break;
                }
                break;
            case 2:
                m52 m52Var = (m52) obj2;
                Runnable runnable = (Runnable) obj;
                if (z8bVar == m52Var.K) {
                    m52Var.K = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = m52Var.I;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = m52Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = m52Var.s;
                        m52Var.s = true;
                        m52Var.setOffsetY(f3);
                        m52Var.h = -1.0f;
                        m52Var.s = z2;
                    }
                    m52Var.n = -2.1474836E9f;
                    break;
                }
                break;
            case 3:
                ((t65) obj2).b(0.0f);
                ((bp4) obj).run();
                break;
            case 4:
                vf8 vf8Var = (vf8) obj2;
                zu7 zu7Var = (zu7) obj;
                LinkedList linkedList = vf8Var.b0;
                vf8Var.a0 = null;
                zu7Var.A = null;
                zu7Var.A();
                if (!z) {
                    zu7Var.f = 1.0f;
                    zu7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        vf8Var.c0.poll();
                        break;
                    }
                }
                break;
            case 5:
                gqa gqaVar = (gqa) obj2;
                z8b z8bVar2 = (z8b) obj;
                if (!z) {
                    gqaVar.A.remove(z8bVar2);
                    z8bVar.d();
                    break;
                }
                break;
            default:
                f02 f02Var = (f02) obj2;
                z8b z8bVar3 = (z8b) obj;
                if (!z) {
                    f02Var.A.remove(z8bVar3);
                    z8bVar.d();
                    break;
                } else {
                    f02Var.getClass();
                    break;
                }
        }
    }
}
