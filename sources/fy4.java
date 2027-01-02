// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy4 implements gt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy4 b;

    public /* synthetic */ fy4(iy4 iy4Var, byte b) {
        this.a = b;
        this.b = iy4Var;
    }

    @Override // gt3
    public final void a(eoa eoaVar, float f, float f2) {
        byte b = this.a;
        iy4 iy4Var = this.b;
        switch (b) {
            case 0:
                iy4Var.b(f / 1000.0f);
                break;
            default:
                iy4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
