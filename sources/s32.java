// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s32 implements nv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // nv3
    public final void a(jza jzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                v32 v32Var = (v32) obj;
                v32Var.w = null;
                if (!z) {
                    v32Var.f = f3;
                    v32Var.c();
                    break;
                } else {
                    v32Var.h = f3;
                    break;
                }
            case 1:
                yz9 yz9Var = (yz9) obj;
                zz9 zz9Var = yz9Var.P;
                if (zz9Var.l0 == jzaVar) {
                    zz9Var.l0 = null;
                    if (!z) {
                        yz9Var.k(f3);
                        break;
                    }
                }
                break;
            default:
                nlb nlbVar = (nlb) obj;
                if (!z) {
                    nlbVar.N0.setTranslationY(f3);
                    nlbVar.N0.L = false;
                    nlbVar.p2 = null;
                    nlbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
