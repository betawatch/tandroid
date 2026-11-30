// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m94 extends AnimatorListenerAdapter {
    public final /* synthetic */ o94 a;

    public m94(o94 o94Var) {
        this.a = o94Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o94 o94Var = this.a;
        zn8 zn8Var = o94Var.n;
        TextView textView = o94Var.h;
        jz8 jz8Var = o94Var.f;
        if (o94Var.x) {
            jz8Var.setVisibility(4);
            textView.setVisibility(4);
            zn8Var.setVisibility(0);
        } else {
            if (o94Var.w) {
                jz8Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            zn8Var.setVisibility(8);
        }
    }
}
