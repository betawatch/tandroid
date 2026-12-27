// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ig4 extends AnimatorListenerAdapter {
    public final /* synthetic */ kg4 a;

    public ig4(kg4 kg4Var) {
        this.a = kg4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kg4 kg4Var = this.a;
        n09 n09Var = kg4Var.n;
        TextView textView = kg4Var.h;
        ic9 ic9Var = kg4Var.f;
        if (kg4Var.x) {
            ic9Var.setVisibility(4);
            textView.setVisibility(4);
            n09Var.setVisibility(0);
        } else {
            if (kg4Var.w) {
                ic9Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            n09Var.setVisibility(8);
        }
    }
}
