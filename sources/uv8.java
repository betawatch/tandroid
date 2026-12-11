// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uv8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv8 b;

    public /* synthetic */ uv8(yv8 yv8Var, byte b) {
        this.a = b;
        this.b = yv8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yv8 yv8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (yv8Var.getParent() != null) {
                    ((ViewGroup) yv8Var.getParent()).removeView(yv8Var);
                    break;
                }
                break;
            case 1:
                if (yv8Var.getParent() != null) {
                    ((ViewGroup) yv8Var.getParent()).removeView(yv8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (yv8Var.getParent() != null) {
                    ((ViewGroup) yv8Var.getParent()).removeView(yv8Var);
                    break;
                }
                break;
        }
    }
}
