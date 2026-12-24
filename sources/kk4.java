// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kk4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ y42 b;

    public kk4(y42 y42Var) {
        this.b = y42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                ((vk4) y42Var.d).m0.e();
                break;
            default:
                po4 po4Var = y42Var.b;
                po4Var.setAlpha(1.0f);
                ni9.w0(po4Var);
                ((vk4) y42Var.d).b.removeView(po4Var);
                break;
        }
    }

    public kk4(y42 y42Var, ni9 ni9Var) {
        this.b = y42Var;
    }
}
