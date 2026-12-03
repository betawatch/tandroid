// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut5 b;
    public final /* synthetic */ i68 c;

    public /* synthetic */ st5(ut5 ut5Var, i68 i68Var, byte b) {
        this.a = b;
        this.b = ut5Var;
        this.c = i68Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i68 i68Var = this.c;
        ut5 ut5Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new st5(ut5Var, i68Var, (byte) 1));
                break;
            default:
                ut5Var.i = i68Var.a;
                break;
        }
    }
}
