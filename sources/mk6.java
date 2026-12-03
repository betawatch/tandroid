// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mk6(uk6 uk6Var, int i, byte b) {
        this.a = b;
        this.b = uk6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uk6 uk6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new mk6(uk6Var, i, (byte) 1));
                break;
            case 1:
                uk6Var.z(i);
                break;
            default:
                uk6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
