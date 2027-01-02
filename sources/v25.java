// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class v25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ v25(zy3 zy3Var, int i, byte b) {
        this.a = b;
        this.b = zy3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zy3 zy3Var = this.b;
        switch (b) {
            case 0:
                qx6 qx6Var = ((x25) ((qg2) zy3Var.f).d).d;
                if (qx6Var != null) {
                    qx6Var.j(i);
                    break;
                }
                break;
            default:
                qx6 qx6Var2 = ((x25) ((qg2) zy3Var.f).d).d;
                if (qx6Var2 != null) {
                    qx6Var2.k(i);
                    break;
                }
                break;
        }
    }
}
