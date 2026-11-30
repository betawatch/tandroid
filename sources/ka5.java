// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ka5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb5 b;

    public /* synthetic */ ka5(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lb5 lb5Var = this.b;
        switch (b) {
            case 0:
                lb5Var.O1.setVisibility(4);
                lb5Var.P1.setVisibility(4);
                lb5Var.N1.setVisibility(4);
                break;
            default:
                lb5Var.a2 = null;
                break;
        }
    }
}
