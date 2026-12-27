// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ lg4 a;

    public jg4(lg4 lg4Var) {
        this.a = lg4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        lg4 lg4Var = this.a;
        n19 n19Var = lg4Var.n;
        TextView textView = lg4Var.h;
        id9 id9Var = lg4Var.f;
        if (lg4Var.x) {
            id9Var.setVisibility(4);
            textView.setVisibility(4);
            n19Var.setVisibility(0);
        } else {
            if (lg4Var.w) {
                id9Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            n19Var.setVisibility(8);
        }
    }
}
