// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pq1 extends AnimatorListenerAdapter {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ ku1 d;

    public pq1(ku1 ku1Var, boolean z, Runnable runnable) {
        this.d = ku1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        ku1 ku1Var = this.d;
        ku1Var.l6 = true;
        ((e) ku1Var).fragmentBeginToShow = true;
        ku1Var.Ea = null;
        if (this.b) {
            ku1Var.Ta = false;
        }
        aVar = ((e) ku1Var).actionBar;
        aVar.invalidate();
        ku1Var.q1.invalidate();
        pm.i3(new ko1(this, (byte) 6), 32L);
        this.c.run();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = jq7.f(i).p(null, this.a, true);
    }
}
