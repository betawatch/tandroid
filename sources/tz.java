// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d00 b;

    public /* synthetic */ tz(d00 d00Var, byte b) {
        this.a = b;
        this.b = d00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d00 d00Var = this.b;
        switch (b) {
            case 0:
                d00Var.onBackPressed();
                break;
            default:
                d00Var.V0();
                break;
        }
    }
}
