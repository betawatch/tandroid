// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class d78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m88 b;

    public /* synthetic */ d78(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h78 h78Var;
        Runnable runnable;
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                m88Var.d3 = 0.0f;
                m88Var.b3.setAlpha(1.0f);
                m88Var.b3.setVisibility(8);
                m88Var.b3.k();
                break;
            default:
                super.onAnimationEnd(animator);
                m88Var.x2.e();
                m88Var.r2 = m88Var.Y1;
                f78 f78Var = m88Var.L1;
                if (f78Var != null && (runnable = f78Var.x) != null) {
                    runnable.run();
                    f78Var.x = null;
                }
                if (m88Var.u1 && !m88Var.f2) {
                    cfb cfbVar = ((teb) m88Var.A1).d;
                    if (cfbVar.y) {
                        cfbVar.y = false;
                        cfbVar.U();
                    }
                }
                if (!m88Var.f2 && (h78Var = m88Var.N2) != null) {
                    h78Var.setVisibility(8);
                }
                m88Var.F2 = true;
                m88Var.invalidate();
                break;
        }
    }
}
