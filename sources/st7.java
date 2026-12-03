// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class st7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ st7(eu7 eu7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = eu7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        eu7 eu7Var = this.b;
        switch (b) {
            case 0:
                eu7Var.G = j2;
                eu7Var.H = j;
                break;
            default:
                eu7Var.i(j2, j);
                break;
        }
    }
}
