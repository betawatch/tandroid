// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class es1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wx1 d;

    public es1(wx1 wx1Var, boolean z, boolean z2, boolean z3) {
        this.d = wx1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wx1 wx1Var = this.d;
        wx1Var.f3 = null;
        wx1Var.c3.setVisibility(this.a ? 0 : 4);
        wx1Var.e3.setVisibility(this.b ? 0 : 4);
        wx1Var.d3.setVisibility(this.c ? 0 : 4);
    }
}
