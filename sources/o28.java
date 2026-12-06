// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o28 implements xu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ o28(q38 q38Var, boolean z, byte b) {
        this.a = b;
        this.b = q38Var;
        this.c = z;
    }

    @Override // xu3
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                a38 a38Var = q38Var.W0;
                if (jxaVar == q38Var.c1) {
                    q38Var.c1 = null;
                    if (!z2) {
                        a38Var.setVisibility(8);
                        pd8.e(q38Var.f1).g();
                        a38Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                k28 k28Var = q38Var.M0;
                if (jxaVar == q38Var.V0) {
                    q38Var.V0 = null;
                    if (!z2) {
                        k28Var.setVisibility(8);
                    }
                    k28Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
