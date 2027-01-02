// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw0 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou3 b;

    public /* synthetic */ gw0(ou3 ou3Var, byte b) {
        this.a = b;
        this.b = ou3Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        ou3 ou3Var = this.b;
        switch (b) {
            case 0:
                pm.x1(ou3Var);
                pm.i3((Runnable) obj, 80L);
                break;
            default:
                ou3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
