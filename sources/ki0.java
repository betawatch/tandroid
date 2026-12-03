// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ki0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi0 b;

    public /* synthetic */ ki0(mi0 mi0Var, byte b) {
        this.a = b;
        this.b = mi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mi0 mi0Var = this.b;
        switch (b) {
            case 0:
                mi0Var.a(null, false);
                break;
            default:
                mi0Var.b(true);
                break;
        }
    }
}
