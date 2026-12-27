// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class as1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ rx1 d;

    public as1(rx1 rx1Var, boolean z, boolean z2, boolean z3) {
        this.d = rx1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        rx1 rx1Var = this.d;
        rx1Var.f3 = null;
        rx1Var.c3.setVisibility(this.a ? 0 : 4);
        rx1Var.e3.setVisibility(this.b ? 0 : 4);
        rx1Var.d3.setVisibility(this.c ? 0 : 4);
    }
}
