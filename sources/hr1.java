// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hr1 extends AnimatorListenerAdapter {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ zv1 d;

    public hr1(zv1 zv1Var, boolean z, Runnable runnable) {
        this.d = zv1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        zv1 zv1Var = this.d;
        zv1Var.h6 = true;
        ((e) zv1Var).fragmentBeginToShow = true;
        zv1Var.za = null;
        if (this.b) {
            zv1Var.Oa = false;
        }
        aVar = ((e) zv1Var).actionBar;
        aVar.invalidate();
        zv1Var.n1.invalidate();
        bm.h3(new ep1(this, (byte) 5), 32L);
        this.c.run();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = xw7.f(i).p(null, this.a, true);
    }
}
