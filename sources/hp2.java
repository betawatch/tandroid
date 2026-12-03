// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ hp2(np2 np2Var, long j, byte b) {
        this.a = b;
        this.b = np2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                np2Var.a0(j);
                break;
            default:
                np2Var.presentFragment(bw1.ga(j));
                break;
        }
    }
}
