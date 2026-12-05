// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ db4 a;

    public bb4(db4 db4Var) {
        this.a = db4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        db4 db4Var = this.a;
        dr8 dr8Var = db4Var.n;
        TextView textView = db4Var.h;
        l29 l29Var = db4Var.f;
        if (db4Var.x) {
            l29Var.setVisibility(4);
            textView.setVisibility(4);
            dr8Var.setVisibility(0);
        } else {
            if (db4Var.w) {
                l29Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            dr8Var.setVisibility(8);
        }
    }
}
