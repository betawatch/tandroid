// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s88 b;

    public /* synthetic */ o88(s88 s88Var, byte b) {
        this.a = b;
        this.b = s88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s88 s88Var = this.b;
        switch (b) {
            case 0:
                if (s88Var.j2) {
                    s88Var.j2 = false;
                    s88Var.b2.setLoading(false);
                    s88Var.W0();
                    break;
                }
                break;
            case 1:
                if (!s88Var.h2) {
                    s88Var.h2 = true;
                    s88Var.g2 = false;
                    s88Var.f2 = false;
                    s88Var.dismiss();
                    Runnable runnable = s88Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!s88Var.i2) {
                    s88Var.i2 = true;
                    Runnable runnable2 = s88Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 2:
                s88Var.V0();
                break;
            default:
                s88Var.dismiss();
                break;
        }
    }
}
