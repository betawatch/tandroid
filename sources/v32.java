// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v32 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ w32 b;

    public v32(w32 w32Var) {
        this.b = w32Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w32 w32Var = this.b;
        switch (b) {
            case 0:
                ((y32) w32Var.d).V.e();
                break;
            default:
                ul4 ul4Var = w32Var.b;
                ul4Var.setAlpha(1.0f);
                fb9.w0(ul4Var);
                ((y32) w32Var.d).Y.r.removeView(ul4Var);
                break;
        }
    }

    public v32(w32 w32Var, fb9 fb9Var) {
        this.b = w32Var;
    }
}
