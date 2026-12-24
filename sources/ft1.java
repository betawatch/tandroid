// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ft1 extends AnimatorListenerAdapter {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ yx1 d;

    public ft1(yx1 yx1Var, boolean z, Runnable runnable) {
        this.d = yx1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        yx1 yx1Var = this.d;
        yx1Var.k6 = true;
        ((e) yx1Var).fragmentBeginToShow = true;
        yx1Var.Da = null;
        if (this.b) {
            yx1Var.Sa = false;
        }
        aVar = ((e) yx1Var).actionBar;
        aVar.invalidate();
        yx1Var.q1.invalidate();
        cn.h3(new zq1(this, (byte) 6), 32L);
        this.c.run();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = j38.f(i).p(null, this.a, true);
    }
}
