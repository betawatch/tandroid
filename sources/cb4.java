// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class cb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ eb4 a;

    public cb4(eb4 eb4Var) {
        this.a = eb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        eb4 eb4Var = this.a;
        up8 up8Var = eb4Var.n;
        TextView textView = eb4Var.h;
        e19 e19Var = eb4Var.f;
        if (eb4Var.x) {
            e19Var.setVisibility(4);
            textView.setVisibility(4);
            up8Var.setVisibility(0);
        } else {
            if (eb4Var.w) {
                e19Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            up8Var.setVisibility(8);
        }
    }
}
