// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv7 b;

    public /* synthetic */ rv7(vv7 vv7Var, byte b) {
        this.a = b;
        this.b = vv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vv7 vv7Var = this.b;
        switch (b) {
            case 0:
                if (vv7Var.j2) {
                    vv7Var.j2 = false;
                    vv7Var.b2.setLoading(false);
                    vv7Var.W0();
                    break;
                }
                break;
            case 1:
                if (!vv7Var.h2) {
                    vv7Var.h2 = true;
                    vv7Var.g2 = false;
                    vv7Var.f2 = false;
                    vv7Var.dismiss();
                    Runnable runnable = vv7Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!vv7Var.i2) {
                    vv7Var.i2 = true;
                    Runnable runnable2 = vv7Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 2:
                vv7Var.V0();
                break;
            default:
                vv7Var.dismiss();
                break;
        }
    }
}
