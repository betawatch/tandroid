// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class cf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw5 b;
    public final /* synthetic */ lf6 c;

    public /* synthetic */ cf6(pw5 pw5Var, lf6 lf6Var, byte b) {
        this.a = b;
        this.b = pw5Var;
        this.c = lf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lf6 lf6Var = this.c;
        pw5 pw5Var = this.b;
        switch (b) {
            case 0:
                pw5Var.run();
                lf6Var.a();
                break;
            default:
                pw5Var.run();
                lf6Var.a();
                break;
        }
    }
}
