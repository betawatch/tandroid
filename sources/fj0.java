// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj0 b;

    public /* synthetic */ fj0(hj0 hj0Var, byte b) {
        this.a = b;
        this.b = hj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hj0 hj0Var = this.b;
        switch (b) {
            case 0:
                hj0Var.a(null, false);
                break;
            default:
                hj0Var.b(true);
                break;
        }
    }
}
