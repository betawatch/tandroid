// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef9 b;

    public /* synthetic */ df9(ef9 ef9Var, byte b) {
        this.a = b;
        this.b = ef9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef9 ef9Var = this.b;
        switch (b) {
            case 0:
                gf9 gf9Var = ef9Var.b.d;
                if (gf9Var != null) {
                    gf9Var.postRunnable(gf9Var.x);
                    break;
                }
                break;
            case 1:
                gf9 gf9Var2 = ef9Var.b.d;
                if (gf9Var2 != null) {
                    gf9Var2.postRunnable(gf9Var2.x);
                    break;
                }
                break;
            default:
                if9 if9Var = ef9Var.b;
                gf9 gf9Var3 = if9Var.d;
                gf9Var3.getClass();
                gf9Var3.postRunnable(new ff9(gf9Var3, (byte) 1));
                if9Var.d = null;
                break;
        }
    }
}
