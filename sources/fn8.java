// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fn8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in8 b;

    public /* synthetic */ fn8(in8 in8Var, byte b) {
        this.a = b;
        this.b = in8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        in8 in8Var = this.b;
        switch (b) {
            case 0:
                in8Var.v1 = null;
                break;
            default:
                in8Var.w1 = null;
                break;
        }
    }
}
