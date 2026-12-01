// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an8 b;

    public /* synthetic */ rm8(an8 an8Var, boolean z) {
        this.a = (byte) 0;
        this.b = an8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an8 an8Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new rm8(an8Var, (byte) 3));
                yc2 yc2Var = an8Var.M;
                if (yc2Var != null) {
                    yc2Var.setVisibility(0);
                    yc2 yc2Var2 = an8Var.M;
                    yc2Var2.d6 = null;
                    yc2Var2.invalidate();
                }
                hu1 hu1Var = an8Var.f0;
                if (hu1Var != null) {
                    gl.d3(hu1Var);
                    an8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                an8Var.b(false);
                break;
            case 2:
                an8Var.b(false);
                break;
            default:
                an8Var.c();
                break;
        }
    }

    public /* synthetic */ rm8(an8 an8Var, byte b) {
        this.a = b;
        this.b = an8Var;
    }
}
