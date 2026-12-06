// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc0 b;

    public /* synthetic */ bc0(rc0 rc0Var, byte b) {
        this.a = b;
        this.b = rc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rc0 rc0Var = this.b;
        switch (b) {
            case 0:
                if (!rc0Var.V) {
                    if (rc0Var.O <= 0.0f) {
                        rc0Var.l0(!rc0Var.a.w, true, false);
                        break;
                    } else {
                        if (rc0Var.N != null) {
                            rc0Var.F = 1.0f;
                            rc0Var.G = true;
                        }
                        ul.v1(rc0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                rc0Var.getClass();
                rc0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
