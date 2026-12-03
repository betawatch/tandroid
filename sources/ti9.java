// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi9 b;

    public /* synthetic */ ti9(wi9 wi9Var, byte b) {
        this.a = b;
        this.b = wi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi9 wi9Var = this.b;
        switch (b) {
            case 0:
                wi9Var.T0();
                break;
            default:
                wi9Var.Z1.O(true);
                ol.e3(new ti9(wi9Var, (byte) 0), 150L);
                break;
        }
    }
}
