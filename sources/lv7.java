// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pv7 b;

    public /* synthetic */ lv7(pv7 pv7Var, byte b) {
        this.a = b;
        this.b = pv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pv7 pv7Var = this.b;
        switch (b) {
            case 0:
                if (pv7Var.k2) {
                    pv7Var.k2 = false;
                    pv7Var.c2.setLoading(false);
                    pv7Var.b1();
                    break;
                }
                break;
            case 1:
                if (!pv7Var.i2) {
                    pv7Var.i2 = true;
                    pv7Var.h2 = false;
                    pv7Var.g2 = false;
                    pv7Var.dismiss();
                    Runnable runnable = pv7Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!pv7Var.j2) {
                    pv7Var.j2 = true;
                    m85 m85Var = pv7Var.s2;
                    if (m85Var != null) {
                        m85Var.run();
                        break;
                    }
                }
                break;
            case 2:
                pv7Var.a1();
                break;
            default:
                pv7Var.dismiss();
                break;
        }
    }
}
