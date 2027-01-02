// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb1 implements gt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb1 b;

    public /* synthetic */ bb1(hb1 hb1Var, byte b) {
        this.a = b;
        this.b = hb1Var;
    }

    @Override // gt3
    public final void a(eoa eoaVar, float f, float f2) {
        byte b = this.a;
        hb1 hb1Var = this.b;
        switch (b) {
            case 0:
                hb1Var.g0 = hb1Var.S ? f / 500.0f : 1.0f - (f / 500.0f);
                hb1Var.fragmentView.invalidate();
                break;
            default:
                hb1Var.J = f / 500.0f;
                hb1Var.fragmentView.invalidate();
                break;
        }
    }
}
