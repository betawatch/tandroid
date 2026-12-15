// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sv7 b;

    public /* synthetic */ jv7(sv7 sv7Var, byte b) {
        this.a = b;
        this.b = sv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sv7 sv7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                sv7Var.c();
                break;
            case 1:
                sv7Var.getClass();
                sv7Var.i = new jv7(sv7Var, (byte) 2);
                break;
            default:
                sv7Var.o();
                break;
        }
    }
}
