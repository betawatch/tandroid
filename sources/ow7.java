// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class ow7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xw7 b;

    public /* synthetic */ ow7(xw7 xw7Var, byte b) {
        this.a = b;
        this.b = xw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xw7 xw7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                xw7Var.c();
                break;
            case 1:
                xw7Var.getClass();
                xw7Var.i = new ow7(xw7Var, (byte) 2);
                break;
            default:
                xw7Var.o();
                break;
        }
    }
}
