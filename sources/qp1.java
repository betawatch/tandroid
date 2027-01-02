// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ qp1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kz1 kz1Var;
        FrameLayout frameLayout;
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                if (ku1Var.h3 == this && (kz1Var = ku1Var.f1) != null && (frameLayout = ku1Var.g3) != null) {
                    kz1Var.j(frameLayout, false, true);
                    break;
                }
                break;
            case 1:
                n57 n57Var = ku1Var.A5;
                if (n57Var != null && ku1Var.u9 != null) {
                    int max = Math.max(0, n57Var.k.ttl_period - (ku1Var.getConnectionsManager().getCurrentTime() - ku1Var.A5.k.date));
                    ku1Var.u9.setSubtext(md6.a0(null, null, 2131753807, max < 86400 ? pm.h0(max, false, true) : md6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
                    pm.i3(ku1Var.v9, 1000L);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = ku1Var.Ea;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    ku1Var.Ea.start();
                    break;
                }
                break;
        }
    }
}
