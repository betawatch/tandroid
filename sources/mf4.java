// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mf4 extends AnimatorListenerAdapter {
    public final /* synthetic */ of4 a;

    public mf4(of4 of4Var) {
        this.a = of4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        of4 of4Var = this.a;
        d09 d09Var = of4Var.n;
        TextView textView = of4Var.h;
        ub9 ub9Var = of4Var.f;
        if (of4Var.x) {
            ub9Var.setVisibility(4);
            textView.setVisibility(4);
            d09Var.setVisibility(0);
        } else {
            if (of4Var.w) {
                ub9Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            d09Var.setVisibility(8);
        }
    }
}
