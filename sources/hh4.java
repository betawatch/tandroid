// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi4 b;

    public /* synthetic */ hh4(gi4 gi4Var, byte b) {
        this.a = b;
        this.b = gi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gi4 gi4Var = this.b;
        switch (b) {
            case 0:
                gi4Var.p0();
                break;
            default:
                gi4Var.o0();
                break;
        }
    }
}
