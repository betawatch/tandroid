// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ fu9(su9 su9Var, Exception exc, byte b) {
        this.a = b;
        this.b = su9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        su9 su9Var = this.b;
        switch (b) {
            case 0:
                su9Var.h(exc);
                break;
            case 1:
                su9Var.h(exc);
                break;
            case 2:
                su9Var.h(exc);
                break;
            default:
                su9Var.h(exc);
                break;
        }
    }
}
