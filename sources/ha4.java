// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
