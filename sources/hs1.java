// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hs1 extends AnimatorListenerAdapter {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ zw1 d;

    public hs1(zw1 zw1Var, boolean z, Runnable runnable) {
        this.d = zw1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        zw1 zw1Var = this.d;
        zw1Var.j6 = true;
        ((e) zw1Var).fragmentBeginToShow = true;
        zw1Var.Ba = null;
        if (this.b) {
            zw1Var.Qa = false;
        }
        aVar = ((e) zw1Var).actionBar;
        aVar.invalidate();
        zw1Var.p1.invalidate();
        cm.g3(new fq1(this, (byte) 4), 32L);
        this.c.run();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = v18.f(i).p(null, this.a, true);
    }
}
