// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ bw1 d;

    public dq1(bw1 bw1Var, boolean z, boolean z2, boolean z3) {
        this.d = bw1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bw1 bw1Var = this.d;
        bw1Var.b3 = null;
        bw1Var.Y2.setVisibility(this.a ? 0 : 4);
        bw1Var.a3.setVisibility(this.b ? 0 : 4);
        bw1Var.Z2.setVisibility(this.c ? 0 : 4);
    }
}
