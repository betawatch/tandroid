// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hc9 extends AnimatorListenerAdapter {
    public final /* synthetic */ gc9 a;
    public final /* synthetic */ ic9 b;

    public hc9(ic9 ic9Var, gc9 gc9Var) {
        this.b = ic9Var;
        this.a = gc9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        gc9 gc9Var = this.a;
        gc9Var.setLayerType(0, null);
        this.b.d.removeView(gc9Var);
    }
}
