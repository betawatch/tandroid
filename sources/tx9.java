// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ tx9(gy9 gy9Var, Exception exc, byte b) {
        this.a = b;
        this.b = gy9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        gy9 gy9Var = this.b;
        switch (b) {
            case 0:
                gy9Var.h(exc);
                break;
            case 1:
                gy9Var.h(exc);
                break;
            case 2:
                gy9Var.h(exc);
                break;
            default:
                gy9Var.h(exc);
                break;
        }
    }
}
