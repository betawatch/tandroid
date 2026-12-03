// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z88 b;

    public /* synthetic */ o88(z88 z88Var, byte b) {
        this.a = b;
        this.b = z88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z88 z88Var = this.b;
        switch (b) {
            case 0:
                if (z88Var.H) {
                    z88Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                z88Var.h();
                break;
            default:
                int i = z88.r0;
                z88Var.h();
                break;
        }
    }
}
