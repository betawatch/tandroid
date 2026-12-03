// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;

    public /* synthetic */ t47(c57 c57Var, byte b) {
        this.a = b;
        this.b = c57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                c57Var.e();
                break;
            case 1:
                c57.k(c57Var.q, true, true);
                break;
            default:
                c57Var.e();
                break;
        }
    }
}
