// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o94 extends AnimatorListenerAdapter {
    public final /* synthetic */ q94 a;

    public o94(q94 q94Var) {
        this.a = q94Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        q94 q94Var = this.a;
        if (q94Var.r) {
            q94Var.d.setVisibility(4);
        } else {
            q94Var.e.setVisibility(4);
        }
    }
}
