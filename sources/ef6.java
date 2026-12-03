// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ef6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ef6(pf6 pf6Var, int i, byte b) {
        this.a = b;
        this.b = pf6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pf6 pf6Var = this.b;
        switch (b) {
            case 0:
                pf6Var.P = false;
                pf6Var.j(i);
                break;
            case 1:
                pf6Var.P = false;
                pf6Var.j(i);
                break;
            case 2:
                pf6Var.Z0(i, null, true, null);
                break;
            default:
                pf6Var.Z0(i, null, true, null);
                break;
        }
    }
}
