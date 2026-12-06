// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti3 b;

    public /* synthetic */ ii3(ti3 ti3Var, byte b) {
        this.a = b;
        this.b = ti3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti3 ti3Var = this.b;
        switch (b) {
            case 0:
                ti3Var.p(true, false);
                break;
            case 1:
                uk5 uk5Var = ti3Var.K;
                if (uk5Var != null) {
                    uk5Var.f(true);
                }
                ti3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                ti3Var.c();
                break;
        }
    }
}
