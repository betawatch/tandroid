// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class o25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xz3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ o25(xz3 xz3Var, int i, byte b) {
        this.a = b;
        this.b = xz3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xz3 xz3Var = this.b;
        switch (b) {
            case 0:
                nz6 nz6Var = ((q25) ((vn3) xz3Var.f).d).d;
                if (nz6Var != null) {
                    nz6Var.j(i);
                    break;
                }
                break;
            default:
                nz6 nz6Var2 = ((q25) ((vn3) xz3Var.f).d).d;
                if (nz6Var2 != null) {
                    nz6Var2.k(i);
                    break;
                }
                break;
        }
    }
}
