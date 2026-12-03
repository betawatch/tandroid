// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tya extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q88 b;
    public final /* synthetic */ p0b c;

    /* JADX WARN: Multi-variable type inference failed */
    public tya(p0b p0bVar, int i, q88 q88Var) {
        this.c = p0bVar;
        this.a = i;
        this.b = q88Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        p0b p0bVar = this.c;
        p0bVar.J1();
        zya zyaVar = p0bVar.X1;
        byte b = this.a;
        zyaVar.setVisibility(b == 0 ? 0 : 8);
        p0bVar.j2.setVisibility(b == 1 ? 0 : 8);
        p0bVar.s2.setVisibility(b == 2 ? 0 : 8);
        p0bVar.u2.setVisibility(b == 3 ? 0 : 8);
        p0bVar.w2();
        p0bVar.T2 = null;
        q88 q88Var = this.b;
        if (q88Var != null) {
            q88Var.run();
        }
    }
}
