// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ey8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy8 b;

    public /* synthetic */ ey8(iy8 iy8Var, byte b) {
        this.a = b;
        this.b = iy8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        iy8 iy8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (iy8Var.getParent() != null) {
                    ((ViewGroup) iy8Var.getParent()).removeView(iy8Var);
                    break;
                }
                break;
            case 1:
                if (iy8Var.getParent() != null) {
                    ((ViewGroup) iy8Var.getParent()).removeView(iy8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (iy8Var.getParent() != null) {
                    ((ViewGroup) iy8Var.getParent()).removeView(iy8Var);
                    break;
                }
                break;
        }
    }
}
