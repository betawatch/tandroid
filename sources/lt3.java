// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class lt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt3 b;
    public final /* synthetic */ ot3 c;

    public /* synthetic */ lt3(nt3 nt3Var, ot3 ot3Var, byte b) {
        this.a = b;
        this.b = nt3Var;
        this.c = ot3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ot3 ot3Var = this.c;
        nt3 nt3Var = this.b;
        switch (b) {
            case 0:
                ot3Var.I(nt3Var.a, nt3Var.b);
                break;
            default:
                ot3Var.y(nt3Var.a, nt3Var.b);
                break;
        }
    }
}
