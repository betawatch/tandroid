// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ hb4 a;

    public fb4(hb4 hb4Var) {
        this.a = hb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hb4 hb4Var = this.a;
        kr8 kr8Var = hb4Var.n;
        TextView textView = hb4Var.h;
        u29 u29Var = hb4Var.f;
        if (hb4Var.x) {
            u29Var.setVisibility(4);
            textView.setVisibility(4);
            kr8Var.setVisibility(0);
        } else {
            if (hb4Var.w) {
                u29Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            kr8Var.setVisibility(8);
        }
    }
}
