// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ha4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ja4 a;

    public ha4(ja4 ja4Var) {
        this.a = ja4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ja4 ja4Var = this.a;
        fp8 fp8Var = ja4Var.n;
        TextView textView = ja4Var.h;
        n09 n09Var = ja4Var.f;
        if (ja4Var.x) {
            n09Var.setVisibility(4);
            textView.setVisibility(4);
            fp8Var.setVisibility(0);
        } else {
            if (ja4Var.w) {
                n09Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            fp8Var.setVisibility(8);
        }
    }
}
