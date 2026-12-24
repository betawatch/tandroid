// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d31 implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // rv3
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ys0 ys0Var = (ys0) obj;
                ((f31) obj2).setInOutOffset(0.0f);
                if (!z) {
                    ys0Var.run();
                    break;
                }
                break;
            case 1:
                u22 u22Var = (u22) obj2;
                cs0 cs0Var = (cs0) obj;
                if (u22Var.z2 == l1bVar) {
                    u22Var.H1.E(1.0f);
                    u22Var.I1.E(1.0f);
                    u22Var.H1.u();
                    u22Var.I1.u();
                    u22Var.d.invalidate();
                    cs0Var.run();
                    break;
                }
                break;
            case 2:
                o32 o32Var = (o32) obj2;
                Runnable runnable = (Runnable) obj;
                if (l1bVar == o32Var.H) {
                    o32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = o32Var.F;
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
                ((y15) obj2).b(0.0f);
                ((mn4) obj).run();
                break;
            case 4:
                n98 n98Var = (n98) obj2;
                cp7 cp7Var = (cp7) obj;
                LinkedList linkedList = n98Var.V;
                n98Var.U = null;
                cp7Var.A = null;
                cp7Var.A();
                if (!z) {
                    cp7Var.f = 1.0f;
                    cp7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        n98Var.W.poll();
                        break;
                    }
                }
                break;
            case 5:
                zia ziaVar = (zia) obj2;
                l1b l1bVar2 = (l1b) obj;
                if (!z) {
                    ziaVar.A.remove(l1bVar2);
                    l1bVar.d();
                    break;
                }
                break;
            default:
                jy1 jy1Var = (jy1) obj2;
                l1b l1bVar3 = (l1b) obj;
                if (!z) {
                    jy1Var.A.remove(l1bVar3);
                    l1bVar.d();
                    break;
                } else {
                    jy1Var.getClass();
                    break;
                }
        }
    }
}
