// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dp4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ w62 b;

    public dp4(w62 w62Var) {
        this.b = w62Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w62 w62Var = this.b;
        switch (b) {
            case 0:
                ((op4) w62Var.d).p0.e();
                break;
            default:
                it4 it4Var = w62Var.b;
                it4Var.setAlpha(1.0f);
                ap9.w0(it4Var);
                ((op4) w62Var.d).b.removeView(it4Var);
                break;
        }
    }

    public dp4(w62 w62Var, ap9 ap9Var) {
        this.b = w62Var;
    }
}
