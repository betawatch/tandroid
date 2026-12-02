// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff9 b;

    public /* synthetic */ ef9(ff9 ff9Var, byte b) {
        this.a = b;
        this.b = ff9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ff9 ff9Var = this.b;
        switch (b) {
            case 0:
                hf9 hf9Var = ff9Var.b.d;
                if (hf9Var != null) {
                    hf9Var.postRunnable(hf9Var.x);
                    break;
                }
                break;
            case 1:
                hf9 hf9Var2 = ff9Var.b.d;
                if (hf9Var2 != null) {
                    hf9Var2.postRunnable(hf9Var2.x);
                    break;
                }
                break;
            default:
                jf9 jf9Var = ff9Var.b;
                hf9 hf9Var3 = jf9Var.d;
                hf9Var3.getClass();
                hf9Var3.postRunnable(new gf9(hf9Var3, (byte) 1));
                jf9Var.d = null;
                break;
        }
    }
}
