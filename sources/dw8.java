// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dw8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw8 b;

    public /* synthetic */ dw8(hw8 hw8Var, byte b) {
        this.a = b;
        this.b = hw8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hw8 hw8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (hw8Var.getParent() != null) {
                    ((ViewGroup) hw8Var.getParent()).removeView(hw8Var);
                    break;
                }
                break;
            case 1:
                if (hw8Var.getParent() != null) {
                    ((ViewGroup) hw8Var.getParent()).removeView(hw8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (hw8Var.getParent() != null) {
                    ((ViewGroup) hw8Var.getParent()).removeView(hw8Var);
                    break;
                }
                break;
        }
    }
}
