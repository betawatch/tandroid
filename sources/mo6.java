// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class mo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mo6(xo6 xo6Var, int i, byte b) {
        this.a = b;
        this.b = xo6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xo6 xo6Var = this.b;
        switch (b) {
            case 0:
                xo6Var.P = false;
                xo6Var.j(i);
                break;
            case 1:
                xo6Var.P = false;
                xo6Var.j(i);
                break;
            case 2:
                xo6Var.Z0(i, null, true, null);
                break;
            default:
                xo6Var.Z0(i, null, true, null);
                break;
        }
    }
}
