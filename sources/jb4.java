// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ lb4 a;

    public jb4(lb4 lb4Var) {
        this.a = lb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        lb4 lb4Var = this.a;
        if (lb4Var.r) {
            lb4Var.d.setVisibility(4);
        } else {
            lb4Var.e.setVisibility(4);
        }
    }
}
