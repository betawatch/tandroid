// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k94 extends AnimatorListenerAdapter {
    public final /* synthetic */ m94 a;

    public k94(m94 m94Var) {
        this.a = m94Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m94 m94Var = this.a;
        rm8 rm8Var = m94Var.n;
        TextView textView = m94Var.h;
        ay8 ay8Var = m94Var.f;
        if (m94Var.x) {
            ay8Var.setVisibility(4);
            textView.setVisibility(4);
            rm8Var.setVisibility(0);
        } else {
            if (m94Var.w) {
                ay8Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            rm8Var.setVisibility(8);
        }
    }
}
