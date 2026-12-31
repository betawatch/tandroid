// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class e28 implements pu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g38 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ e28(g38 g38Var, boolean z, byte b) {
        this.a = b;
        this.b = g38Var;
        this.c = z;
    }

    @Override // pu3
    public final void a(ata ataVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                r28 r28Var = g38Var.c1;
                if (ataVar == g38Var.i1) {
                    g38Var.i1 = null;
                    if (!z2) {
                        r28Var.setVisibility(8);
                        jc8.e(g38Var.l1).g();
                        r28Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                a28 a28Var = g38Var.Q0;
                if (ataVar == g38Var.b1) {
                    g38Var.b1 = null;
                    if (!z2) {
                        a28Var.setVisibility(8);
                    }
                    a28Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
