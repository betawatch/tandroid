// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l28 b;
    public final /* synthetic */ dy c;

    public /* synthetic */ j28(l28 l28Var, dy dyVar, byte b) {
        this.a = b;
        this.b = l28Var;
        this.c = dyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dy dyVar = this.c;
        l28 l28Var = this.b;
        switch (b) {
            case 0:
                l28Var.p(dyVar, true);
                break;
            default:
                l28Var.f.f(new j28(l28Var, dyVar, (byte) 0));
                break;
        }
    }
}
