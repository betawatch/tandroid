// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi9 b;

    public /* synthetic */ ei9(hi9 hi9Var, byte b) {
        this.a = b;
        this.b = hi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hi9 hi9Var = this.b;
        switch (b) {
            case 0:
                hi9Var.T0();
                break;
            default:
                hi9Var.Z1.O(true);
                gl.e3(new ei9(hi9Var, (byte) 0), 150L);
                break;
        }
    }
}
