// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mm9(xn9 xn9Var, int i, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.l4(i);
                break;
            case 1:
                xn9Var.k4(i);
                break;
            case 2:
                xn9Var.m4(i);
                break;
            default:
                xn9Var.scrollBy(0, i);
                break;
        }
    }
}
