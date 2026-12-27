// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um5 b;

    public /* synthetic */ pm5(um5 um5Var, byte b) {
        this.a = b;
        this.b = um5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        um5 um5Var = this.b;
        switch (b) {
            case 0:
                um5Var.b.setVisibility(8);
                um5Var.I = false;
                um5Var.J = 0.0f;
                break;
            default:
                um5Var.e.setVisibility(8);
                break;
        }
    }
}
