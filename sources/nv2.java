// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aw2 b;

    public /* synthetic */ nv2(aw2 aw2Var, byte b) {
        this.a = b;
        this.b = aw2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aw2 aw2Var = this.b;
        switch (b) {
            case 0:
                aw2Var.c0 = null;
                break;
            case 1:
                aw2Var.A.e0(null);
                d18 d18Var = aw2Var.C;
                if (d18Var != null) {
                    d18Var.a();
                    aw2Var.z.removeView(aw2Var.C);
                    aw2Var.C = null;
                    break;
                }
                break;
            default:
                aw2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(q33.h).start();
                break;
        }
    }
}
