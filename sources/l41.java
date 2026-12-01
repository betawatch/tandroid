// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s41 b;

    public /* synthetic */ l41(s41 s41Var, byte b) {
        this.a = b;
        this.b = s41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s41 s41Var = this.b;
        switch (b) {
            case 0:
                s41Var.j0();
                break;
            case 1:
                s41Var.n0();
                break;
            default:
                l41 l41Var = s41Var.e;
                gl.r(l41Var);
                gl.e3(l41Var, 5000L);
                break;
        }
    }
}
