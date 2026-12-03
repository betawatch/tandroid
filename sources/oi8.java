// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si8 b;

    public /* synthetic */ oi8(si8 si8Var, byte b) {
        this.a = b;
        this.b = si8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si8 si8Var = this.b;
        switch (b) {
            case 0:
                si8Var.d();
                break;
            default:
                si8Var.f();
                break;
        }
    }
}
