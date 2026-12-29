// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pr1 extends AnimatorListenerAdapter {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ yv1 d;

    public pr1(yv1 yv1Var, boolean z, Runnable runnable) {
        this.d = yv1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        yv1 yv1Var = this.d;
        yv1Var.l6 = true;
        ((e) yv1Var).fragmentBeginToShow = true;
        yv1Var.Ea = null;
        if (this.b) {
            yv1Var.Ta = false;
        }
        aVar = ((e) yv1Var).actionBar;
        aVar.invalidate();
        yv1Var.q1.invalidate();
        nm.i3(new jp1(this, (byte) 6), 32L);
        this.c.run();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = ex7.f(i).p(null, this.a, true);
    }
}
