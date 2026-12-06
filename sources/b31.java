// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b31 implements xu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // xu3
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ys0 ys0Var = (ys0) obj;
                ((d31) obj2).setInOutOffset(0.0f);
                if (!z) {
                    ys0Var.run();
                    break;
                }
                break;
            case 1:
                b32 b32Var = (b32) obj2;
                yr0 yr0Var = (yr0) obj;
                if (b32Var.z2 == jxaVar) {
                    b32Var.H1.D(1.0f);
                    b32Var.I1.D(1.0f);
                    b32Var.H1.u();
                    b32Var.I1.u();
                    b32Var.d.invalidate();
                    yr0Var.run();
                    break;
                }
                break;
            case 2:
                v32 v32Var = (v32) obj2;
                Runnable runnable = (Runnable) obj;
                if (jxaVar == v32Var.H) {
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
                ((xz4) obj2).b(0.0f);
                ((sk4) obj).run();
                break;
            case 4:
                v58 v58Var = (v58) obj2;
                em7 em7Var = (em7) obj;
                LinkedList linkedList = v58Var.V;
                v58Var.U = null;
                em7Var.A = null;
                em7Var.z();
                if (!z) {
                    em7Var.f = 1.0f;
                    em7Var.z();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        v58Var.W.poll();
                        break;
                    }
                }
                break;
            case 5:
                ffa ffaVar = (ffa) obj2;
                jxa jxaVar2 = (jxa) obj;
                if (!z) {
                    ffaVar.A.remove(jxaVar2);
                    jxaVar.d();
                    break;
                }
                break;
            default:
                py1 py1Var = (py1) obj2;
                jxa jxaVar3 = (jxa) obj;
                if (!z) {
                    py1Var.A.remove(jxaVar3);
                    jxaVar.d();
                    break;
                } else {
                    py1Var.getClass();
                    break;
                }
        }
    }
}
