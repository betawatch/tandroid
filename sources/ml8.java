// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul8 b;

    public /* synthetic */ ml8(ul8 ul8Var, boolean z) {
        this.a = (byte) 0;
        this.b = ul8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ul8 ul8Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new ml8(ul8Var, (byte) 3));
                fc2 fc2Var = ul8Var.M;
                if (fc2Var != null) {
                    fc2Var.setVisibility(0);
                    fc2 fc2Var2 = ul8Var.M;
                    fc2Var2.d6 = null;
                    fc2Var2.invalidate();
                }
                vt1 vt1Var = ul8Var.f0;
                if (vt1Var != null) {
                    hl.d3(vt1Var);
                    ul8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                ul8Var.b(false);
                break;
            case 2:
                ul8Var.b(false);
                break;
            default:
                ul8Var.c();
                break;
        }
    }

    public /* synthetic */ ml8(ul8 ul8Var, byte b) {
        this.a = b;
        this.b = ul8Var;
    }
}
