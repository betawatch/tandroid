// default package

import java.util.LinkedList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g31 implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // qv3
    public final void a(nza nzaVar, boolean z, float f, float f2) {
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
                if (b32Var.z2 == nzaVar) {
                    b32Var.H1.F(1.0f);
                    b32Var.I1.F(1.0f);
                    b32Var.H1.v();
                    b32Var.I1.v();
                    b32Var.d.invalidate();
                    es0Var.run();
                    break;
                }
                break;
            case 2:
                v32 v32Var = (v32) obj2;
                Runnable runnable = (Runnable) obj;
                if (nzaVar == v32Var.H) {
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
                ((p15) obj2).b(0.0f);
                ((ll4) obj).run();
                break;
            case 4:
                u78 u78Var = (u78) obj2;
                yn7 yn7Var = (yn7) obj;
                LinkedList linkedList = u78Var.V;
                u78Var.U = null;
                yn7Var.A = null;
                yn7Var.A();
                if (!z) {
                    yn7Var.f = 1.0f;
                    yn7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        u78Var.W.poll();
                        break;
                    }
                }
                break;
            case 5:
                bha bhaVar = (bha) obj2;
                nza nzaVar2 = (nza) obj;
                if (!z) {
                    bhaVar.A.remove(nzaVar2);
                    nzaVar.d();
                    break;
                }
                break;
            default:
                qy1 qy1Var = (qy1) obj2;
                nza nzaVar3 = (nza) obj;
                if (!z) {
                    qy1Var.A.remove(nzaVar3);
                    nzaVar.d();
                    break;
                } else {
                    qy1Var.getClass();
                    break;
                }
        }
    }
}
