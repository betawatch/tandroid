// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class oz7 implements ft3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q08 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ oz7(q08 q08Var, boolean z, byte b) {
        this.a = b;
        this.b = q08Var;
        this.c = z;
    }

    @Override // ft3
    public final void a(eoa eoaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        q08 q08Var = this.b;
        switch (b) {
            case 0:
                b08 b08Var = q08Var.c1;
                if (eoaVar == q08Var.i1) {
                    q08Var.i1 = null;
                    if (!z2) {
                        b08Var.setVisibility(8);
                        r98.e(q08Var.l1).g();
                        b08Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                kz7 kz7Var = q08Var.Q0;
                if (eoaVar == q08Var.b1) {
                    q08Var.b1 = null;
                    if (!z2) {
                        kz7Var.setVisibility(8);
                    }
                    kz7Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
