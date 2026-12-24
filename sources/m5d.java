// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class m5d extends AnimatorListenerAdapter {
    public final /* synthetic */ u22 a;
    public final /* synthetic */ y5d b;
    public final /* synthetic */ n5d c;

    public m5d(n5d n5dVar, u22 u22Var, y5d y5dVar) {
        this.c = n5dVar;
        this.a = u22Var;
        this.b = y5dVar;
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
            bm.x1(this.b);
        }
    }
}
