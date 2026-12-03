// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p09 b;
    public final /* synthetic */ int c;

    public /* synthetic */ m09(p09 p09Var, int i, byte b) {
        this.a = b;
        this.b = p09Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p09 p09Var = this.b;
        switch (b) {
            case 0:
                p09Var.b.e(i, p09Var.d.i(i));
                break;
            default:
                p09Var.b.e(i, p09Var.d.i(i));
                break;
        }
    }
}
