// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ke6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ke6(ve6 ve6Var, int i, byte b) {
        this.a = b;
        this.b = ve6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ve6 ve6Var = this.b;
        switch (b) {
            case 0:
                ve6Var.P = false;
                ve6Var.j(i);
                break;
            case 1:
                ve6Var.P = false;
                ve6Var.j(i);
                break;
            case 2:
                ve6Var.Z0(i, null, true, null);
                break;
            default:
                ve6Var.Z0(i, null, true, null);
                break;
        }
    }
}
