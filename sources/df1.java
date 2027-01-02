// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class df1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff1 b;

    public /* synthetic */ df1(ff1 ff1Var, byte b) {
        this.a = b;
        this.b = ff1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ff1 ff1Var = this.b;
        switch (b) {
            case 0:
                ef1 ef1Var = ff1Var.a;
                if (ef1Var != null) {
                    ef1Var.d.requestFocus();
                    pm.J3(ff1Var.a.d);
                    break;
                }
                break;
            default:
                ff1Var.e0();
                break;
        }
    }
}
