// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ei7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi7 b;

    public /* synthetic */ ei7(gi7 gi7Var, byte b) {
        this.a = b;
        this.b = gi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gi7 gi7Var = this.b;
        switch (b) {
            case 0:
                gi7Var.A();
                break;
            case 1:
                gi7Var.a();
                break;
            default:
                gi7Var.p(true);
                break;
        }
    }
}
