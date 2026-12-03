// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf9 b;

    public /* synthetic */ sf9(yf9 yf9Var, byte b) {
        this.a = b;
        this.b = yf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yf9 yf9Var = this.b;
        switch (b) {
            case 0:
                xf9 xf9Var = yf9Var.a;
                if (xf9Var != null) {
                    xf9Var.n();
                    break;
                }
                break;
            case 1:
                yf9Var.c.a(yf9Var.r);
                wf9 wf9Var = yf9Var.d;
                wf9Var.getClass();
                wf9Var.postRunnable(new vf9(wf9Var, (byte) 1));
                yf9Var.d = null;
                break;
            default:
                yf9Var.c.q(yf9Var.y);
                break;
        }
    }
}
