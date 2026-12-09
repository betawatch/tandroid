// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ lb4 a;

    public jb4(lb4 lb4Var) {
        this.a = lb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        lb4 lb4Var = this.a;
        ps8 ps8Var = lb4Var.n;
        TextView textView = lb4Var.h;
        f49 f49Var = lb4Var.f;
        if (lb4Var.x) {
            f49Var.setVisibility(4);
            textView.setVisibility(4);
            ps8Var.setVisibility(0);
        } else {
            if (lb4Var.w) {
                f49Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            ps8Var.setVisibility(8);
        }
    }
}
