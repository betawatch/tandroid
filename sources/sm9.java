// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ wc9 c;

    public /* synthetic */ sm9(xn9 xn9Var, wc9 wc9Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = wc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wc9 wc9Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.setItemAnimator(wc9Var);
                break;
            case 1:
                xn9Var.setItemAnimator(wc9Var);
                break;
            default:
                xn9Var.setItemAnimator(wc9Var);
                break;
        }
    }
}
