// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a31 implements ft3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ft3
    public final void a(eoa eoaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                zs0 zs0Var = (zs0) obj;
                ((c31) obj2).setInOutOffset(0.0f);
                if (!z) {
                    zs0Var.run();
                    break;
                }
                break;
            case 1:
                f12 f12Var = (f12) obj2;
                fs0 fs0Var = (fs0) obj;
                if (f12Var.C2 == eoaVar) {
                    f12Var.K1.D(1.0f);
                    f12Var.L1.D(1.0f);
                    f12Var.K1.u();
                    f12Var.L1.u();
                    f12Var.d.invalidate();
                    fs0Var.run();
                    break;
                }
                break;
            case 2:
                y12 y12Var = (y12) obj2;
                Runnable runnable = (Runnable) obj;
                if (eoaVar == y12Var.K) {
                    y12Var.K = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = y12Var.I;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = y12Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = y12Var.s;
                        y12Var.s = true;
                        y12Var.setOffsetY(f3);
                        y12Var.h = -1.0f;
                        y12Var.s = z2;
                    }
                    y12Var.n = -2.1474836E9f;
                    break;
                }
                break;
            case 3:
                ((iy4) obj2).b(0.0f);
                ((sh4) obj).run();
                break;
            case 4:
                q28 q28Var = (q28) obj2;
                gi7 gi7Var = (gi7) obj;
                LinkedList linkedList = q28Var.b0;
                q28Var.a0 = null;
                gi7Var.A = null;
                gi7Var.A();
                if (!z) {
                    gi7Var.f = 1.0f;
                    gi7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        q28Var.c0.poll();
                        break;
                    }
                }
                break;
            case 5:
                c7a c7aVar = (c7a) obj2;
                eoa eoaVar2 = (eoa) obj;
                if (!z) {
                    c7aVar.A.remove(eoaVar2);
                    eoaVar.d();
                    break;
                }
                break;
            default:
                yw1 yw1Var = (yw1) obj2;
                eoa eoaVar3 = (eoa) obj;
                if (!z) {
                    yw1Var.A.remove(eoaVar3);
                    eoaVar.d();
                    break;
                } else {
                    yw1Var.getClass();
                    break;
                }
        }
    }
}
