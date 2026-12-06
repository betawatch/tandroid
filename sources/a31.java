// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class a31 implements yu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d31 b;
    public final /* synthetic */ pv2 c;

    public /* synthetic */ a31(pv2 pv2Var, d31 d31Var, byte b) {
        this.a = b;
        this.c = pv2Var;
        this.b = d31Var;
    }

    @Override // yu3
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        d31 d31Var = this.b;
        pv2 pv2Var = this.c;
        switch (b) {
            case 0:
                ((yw) pv2Var).accept(Float.valueOf(d31Var.getTranslationY()));
                break;
            default:
                ((o62) pv2Var).accept(Float.valueOf(d31Var.getTranslationY()));
                break;
        }
    }
}
