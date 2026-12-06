// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qzc extends AnimatorListenerAdapter {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ c0d b;
    public final /* synthetic */ rzc c;

    public qzc(rzc rzcVar, b32 b32Var, c0d c0dVar) {
        this.c = rzcVar;
        this.a = b32Var;
        this.b = c0dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.c.a(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.c.a(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            ul.v1(this.b);
        }
    }
}
