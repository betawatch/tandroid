// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ll4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ z42 b;

    public ll4(z42 z42Var) {
        this.b = z42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((vl4) z42Var.d).p0.e();
                break;
            default:
                lp4 lp4Var = z42Var.b;
                lp4Var.setAlpha(1.0f);
                nh9.w0(lp4Var);
                ((vl4) z42Var.d).b.removeView(lp4Var);
                break;
        }
    }

    public ll4(z42 z42Var, nh9 nh9Var) {
        this.b = z42Var;
    }
}
