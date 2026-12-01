// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ia4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ka4 a;

    public ia4(ka4 ka4Var) {
        this.a = ka4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ka4 ka4Var = this.a;
        ep8 ep8Var = ka4Var.n;
        TextView textView = ka4Var.h;
        m09 m09Var = ka4Var.f;
        if (ka4Var.x) {
            m09Var.setVisibility(4);
            textView.setVisibility(4);
            ep8Var.setVisibility(0);
        } else {
            if (ka4Var.w) {
                m09Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            ep8Var.setVisibility(8);
        }
    }
}
