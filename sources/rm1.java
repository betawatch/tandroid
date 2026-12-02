// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
