// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bb5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd5 b;
    public final /* synthetic */ jc5 c;

    public /* synthetic */ bb5(jc5 jc5Var, kd5 kd5Var, byte b) {
        this.a = b;
        this.c = jc5Var;
        this.b = kd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jc5 jc5Var = this.c;
        kd5 kd5Var = this.b;
        switch (b) {
            case 0:
                if (kd5Var.getParent() != null) {
                    jc5Var.b.removeView(kd5Var);
                    break;
                }
                break;
            default:
                if (kd5Var.getParent() != null) {
                    jc5Var.b.removeView(kd5Var);
                    break;
                }
                break;
        }
    }
}
