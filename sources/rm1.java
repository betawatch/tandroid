// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz9 b;

    public /* synthetic */ rm1(gz9 gz9Var, byte b) {
        this.a = b;
        this.b = gz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gz9 gz9Var = this.b;
        switch (b) {
            case 0:
                if (!gz9Var.N) {
                    gz9Var.N = true;
                    gz9Var.a(new rm1(gz9Var, (byte) 2), false);
                    gz9Var.s.invalidate();
                    break;
                }
                break;
            case 1:
                gz9Var.dismiss();
                break;
            case 2:
                gz9Var.getClass();
                gl.d3(new rm1(gz9Var, (byte) 4));
                break;
            case 3:
                gl.d3(new rm1(gz9Var, (byte) 5));
                break;
            case 4:
                gz9Var.c();
                break;
            default:
                gz9Var.b();
                break;
        }
    }
}
