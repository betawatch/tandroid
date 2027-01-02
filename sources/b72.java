// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class b72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu3 b;

    public /* synthetic */ b72(qu3 qu3Var, byte b) {
        this.a = b;
        this.b = qu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qu3 qu3Var = this.b;
        switch (b) {
            case 0:
                pu3 pu3Var = qu3Var.d;
                pu3Var.requestFocus();
                pm.J3(pu3Var);
                break;
            default:
                pm.x1(qu3Var.d);
                break;
        }
    }
}
