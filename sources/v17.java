// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class v17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m27 b;

    public /* synthetic */ v17(m27 m27Var, byte b) {
        this.a = b;
        this.b = m27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                m27Var.m0(new v17(m27Var, (byte) 1));
                break;
            default:
                m27Var.p0();
                break;
        }
    }
}
