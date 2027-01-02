// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp0 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp0 b;

    public /* synthetic */ qp0(wp0 wp0Var, byte b) {
        this.a = b;
        this.b = wp0Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        wp0 wp0Var = this.b;
        switch (b) {
            case 0:
                wp0Var.Y = (ph1) obj;
                break;
            default:
                pm.h3(new d20(wp0Var, (usd) obj, (byte) 17));
                break;
        }
    }
}
