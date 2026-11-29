// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru7 b;

    public /* synthetic */ nu7(ru7 ru7Var, byte b) {
        this.a = b;
        this.b = ru7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ru7 ru7Var = this.b;
        switch (b) {
            case 0:
                if (ru7Var.k2) {
                    ru7Var.k2 = false;
                    ru7Var.c2.setLoading(false);
                    ru7Var.b1();
                    break;
                }
                break;
            case 1:
                if (!ru7Var.i2) {
                    ru7Var.i2 = true;
                    ru7Var.h2 = false;
                    ru7Var.g2 = false;
                    ru7Var.dismiss();
                    Runnable runnable = ru7Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!ru7Var.j2) {
                    ru7Var.j2 = true;
                    d85 d85Var = ru7Var.s2;
                    if (d85Var != null) {
                        d85Var.run();
                        break;
                    }
                }
                break;
            case 2:
                ru7Var.a1();
                break;
            default:
                ru7Var.dismiss();
                break;
        }
    }
}
