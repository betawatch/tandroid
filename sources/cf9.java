// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ if9 b;

    public /* synthetic */ cf9(if9 if9Var, byte b) {
        this.a = b;
        this.b = if9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        if9 if9Var = this.b;
        switch (b) {
            case 0:
                hf9 hf9Var = if9Var.a;
                if (hf9Var != null) {
                    hf9Var.i();
                    break;
                }
                break;
            case 1:
                if9Var.c.a(if9Var.r);
                gf9 gf9Var = if9Var.d;
                gf9Var.getClass();
                gf9Var.postRunnable(new ff9(gf9Var, (byte) 1));
                if9Var.d = null;
                break;
            default:
                if9Var.c.q(if9Var.y);
                break;
        }
    }
}
