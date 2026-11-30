// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ea5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc5 b;
    public final /* synthetic */ lb5 c;

    public /* synthetic */ ea5(lb5 lb5Var, mc5 mc5Var, byte b) {
        this.a = b;
        this.c = lb5Var;
        this.b = mc5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lb5 lb5Var = this.c;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                if (mc5Var.getParent() != null) {
                    lb5Var.b.removeView(mc5Var);
                    break;
                }
                break;
            default:
                if (mc5Var.getParent() != null) {
                    lb5Var.b.removeView(mc5Var);
                    break;
                }
                break;
        }
    }
}
