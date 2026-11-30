// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu4 b;

    public /* synthetic */ cu4(fu4 fu4Var, byte b) {
        this.a = b;
        this.b = fu4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fu4 fu4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                fu4Var.b.d = 0.0f;
                fu4Var.e0 = null;
                fu4Var.j(fu4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                fu4Var.b.d = 0.0f;
                fu4Var.e0 = null;
                fu4Var.j(fu4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                fu4Var.b.d = 0.0f;
                fu4Var.e0 = null;
                fu4Var.j(fu4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                fu4Var.b.d = 0.0f;
                fu4Var.e0 = null;
                fu4Var.j(fu4Var.M);
                break;
        }
    }
}
