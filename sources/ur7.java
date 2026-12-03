// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ur7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds7 b;

    public /* synthetic */ ur7(ds7 ds7Var, byte b) {
        this.a = b;
        this.b = ds7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ds7 ds7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ds7Var.c();
                break;
            case 1:
                ds7Var.getClass();
                ds7Var.i = new ur7(ds7Var, (byte) 2);
                break;
            default:
                ds7Var.o();
                break;
        }
    }
}
