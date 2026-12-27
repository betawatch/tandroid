// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hf2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf2 b;

    public /* synthetic */ hf2(vf2 vf2Var, byte b) {
        this.a = b;
        this.b = vf2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vf2 vf2Var = this.b;
        switch (b) {
            case 0:
                vf2Var.W5.O0 = true;
                vf2Var.invalidate();
                break;
            default:
                vf2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
