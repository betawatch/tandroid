// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv3 b;

    public /* synthetic */ k82(hv3 hv3Var, byte b) {
        this.a = b;
        this.b = hv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hv3 hv3Var = this.b;
        switch (b) {
            case 0:
                gv3 gv3Var = hv3Var.d;
                gv3Var.requestFocus();
                gl.F3(gv3Var);
                break;
            default:
                gl.u1(hv3Var.d);
                break;
        }
    }
}
