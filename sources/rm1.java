// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fz9 b;

    public /* synthetic */ rm1(fz9 fz9Var, byte b) {
        this.a = b;
        this.b = fz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fz9 fz9Var = this.b;
        switch (b) {
            case 0:
                if (!fz9Var.N) {
                    fz9Var.N = true;
                    fz9Var.a(new rm1(fz9Var, (byte) 2), false);
                    fz9Var.s.invalidate();
                    break;
                }
                break;
            case 1:
                fz9Var.dismiss();
                break;
            case 2:
                fz9Var.getClass();
                gl.d3(new rm1(fz9Var, (byte) 4));
                break;
            case 3:
                gl.d3(new rm1(fz9Var, (byte) 5));
                break;
            case 4:
                fz9Var.c();
                break;
            default:
                fz9Var.b();
                break;
        }
    }
}
