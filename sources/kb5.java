// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kb5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb5 b;

    public /* synthetic */ kb5(pb5 pb5Var, byte b) {
        this.a = b;
        this.b = pb5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pb5 pb5Var = this.b;
        switch (b) {
            case 0:
                pb5Var.b.setVisibility(8);
                pb5Var.F = false;
                pb5Var.G = 0.0f;
                break;
            default:
                pb5Var.e.setVisibility(8);
                break;
        }
    }
}
