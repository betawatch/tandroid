// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class sxc extends AnimatorListenerAdapter {
    public final /* synthetic */ x22 a;
    public final /* synthetic */ fyc b;
    public final /* synthetic */ txc c;

    public sxc(txc txcVar, x22 x22Var, fyc fycVar) {
        this.c = txcVar;
        this.a = x22Var;
        this.b = fycVar;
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
            pl.v1(this.b);
        }
    }
}
