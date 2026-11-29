// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ea4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ga4 a;

    public ea4(ga4 ga4Var) {
        this.a = ga4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ga4 ga4Var = this.a;
        an8 an8Var = ga4Var.n;
        TextView textView = ga4Var.h;
        jy8 jy8Var = ga4Var.f;
        if (ga4Var.x) {
            jy8Var.setVisibility(4);
            textView.setVisibility(4);
            an8Var.setVisibility(0);
        } else {
            if (ga4Var.w) {
                jy8Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            an8Var.setVisibility(8);
        }
    }
}
