// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a27 b;

    public /* synthetic */ c27(a27 a27Var, byte b) {
        this.a = b;
        this.b = a27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a27 a27Var = this.b;
        switch (b) {
            case 0:
                a27Var.e();
                break;
            case 1:
                a27.l(a27Var.q, true, true);
                break;
            default:
                a27Var.e();
                break;
        }
    }
}
