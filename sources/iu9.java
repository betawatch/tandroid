// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ iu9(xc9 xc9Var, Exception exc, byte b) {
        this.a = b;
        this.b = xc9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        xc9 xc9Var = this.b;
        switch (b) {
            case 0:
                ((su9) xc9Var.b).h(exc);
                break;
            default:
                su9 su9Var = (su9) xc9Var.b;
                su9Var.m.a("recording segment interrupted in state=".concat(cn9.A(su9Var.b0)), exc);
                int i = su9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        su9Var.E = true;
                        break;
                    }
                } else {
                    su9Var.q();
                    break;
                }
                break;
        }
    }
}
