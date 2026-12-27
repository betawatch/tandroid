// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r41 implements ez3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r41(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ez3
    public final void a(a8b a8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                lu0 lu0Var = (lu0) obj;
                ((t41) obj2).setInOutOffset(0.0f);
                if (!z) {
                    lu0Var.run();
                    break;
                }
                break;
            case 1:
                s42 s42Var = (s42) obj2;
                pt0 pt0Var = (pt0) obj;
                if (s42Var.C2 == a8bVar) {
                    s42Var.K1.D(1.0f);
                    s42Var.L1.D(1.0f);
                    s42Var.K1.u();
                    s42Var.L1.u();
                    s42Var.d.invalidate();
                    pt0Var.run();
                    break;
                }
                break;
            case 2:
                l52 l52Var = (l52) obj2;
                Runnable runnable = (Runnable) obj;
                if (a8bVar == l52Var.K) {
                    l52Var.K = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = l52Var.I;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = l52Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = l52Var.s;
                        l52Var.s = true;
                        l52Var.setOffsetY(f3);
                        l52Var.h = -1.0f;
                        l52Var.s = z2;
                    }
                    l52Var.n = -2.1474836E9f;
                    break;
                }
                break;
            case 3:
                ((s65) obj2).b(0.0f);
                ((ap4) obj).run();
                break;
            case 4:
                ve8 ve8Var = (ve8) obj2;
                lu7 lu7Var = (lu7) obj;
                LinkedList linkedList = ve8Var.b0;
                ve8Var.a0 = null;
                lu7Var.A = null;
                lu7Var.A();
                if (!z) {
                    lu7Var.f = 1.0f;
                    lu7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        ve8Var.c0.poll();
                        break;
                    }
                }
                break;
            case 5:
                hpa hpaVar = (hpa) obj2;
                a8b a8bVar2 = (a8b) obj;
                if (!z) {
                    hpaVar.A.remove(a8bVar2);
                    a8bVar.d();
                    break;
                }
                break;
            default:
                e02 e02Var = (e02) obj2;
                a8b a8bVar3 = (a8b) obj;
                if (!z) {
                    e02Var.A.remove(a8bVar3);
                    a8bVar.d();
                    break;
                } else {
                    e02Var.getClass();
                    break;
                }
        }
    }
}
