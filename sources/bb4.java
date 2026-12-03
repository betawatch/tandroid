// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ db4 a;

    public bb4(db4 db4Var) {
        this.a = db4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        db4 db4Var = this.a;
        tp8 tp8Var = db4Var.n;
        TextView textView = db4Var.h;
        d19 d19Var = db4Var.f;
        if (db4Var.x) {
            d19Var.setVisibility(4);
            textView.setVisibility(4);
            tp8Var.setVisibility(0);
        } else {
            if (db4Var.w) {
                d19Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            tp8Var.setVisibility(8);
        }
    }
}
