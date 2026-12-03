// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;

    public /* synthetic */ bf(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.i(false);
                break;
            case 1:
                gj7Var.i(false);
                break;
            default:
                gj7Var.i(true);
                break;
        }
    }
}
