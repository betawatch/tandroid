// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ml7 b;

    public /* synthetic */ kl7(ml7 ml7Var, byte b) {
        this.a = b;
        this.b = ml7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ml7 ml7Var = this.b;
        switch (b) {
            case 0:
                ml7Var.z();
                break;
            case 1:
                ml7Var.a();
                break;
            default:
                ml7Var.o(true);
                break;
        }
    }
}
