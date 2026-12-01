// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo0 b;

    public /* synthetic */ pn0(eo0 eo0Var, byte b) {
        this.a = b;
        this.b = eo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eo0 eo0Var = this.b;
        switch (b) {
            case 0:
                eo0Var.a(null);
                break;
            default:
                gl.d3(new pn0(eo0Var, (byte) 0));
                break;
        }
    }
}
