// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf4 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg4 b;

    public /* synthetic */ lf4(fg4 fg4Var, byte b) {
        this.a = b;
        this.b = fg4Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        fg4 fg4Var = this.b;
        switch (b) {
            case 0:
                fg4Var.finishFragment();
                break;
            case 1:
            case 3:
                fg4Var.A0((hvb) obj);
                break;
            case 2:
            default:
                fg4Var.z0((hvb) obj);
                break;
        }
    }
}
