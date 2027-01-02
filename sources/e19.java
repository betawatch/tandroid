// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h19 b;

    public /* synthetic */ e19(h19 h19Var, byte b) {
        this.a = b;
        this.b = h19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h19 h19Var = this.b;
        switch (b) {
            case 0:
                if (h19Var.h == null && h19Var.d != null && !h19Var.isFinished && h19Var.getParentActivity() != null) {
                    h19Var.m0(h19Var.d.H0(), 0.0f, true);
                    h19Var.h.setVisibility(4);
                    yy3 yy3Var = h19Var.y;
                    if (yy3Var != null) {
                        yy3Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                yy3 yy3Var2 = h19Var.y;
                if (yy3Var2 != null) {
                    yy3Var2.invalidate();
                }
                h19Var.v0();
                break;
            default:
                h19Var.t0();
                break;
        }
    }
}
