// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ hw1 d;

    public mq1(hw1 hw1Var, boolean z, boolean z2, boolean z3) {
        this.d = hw1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hw1 hw1Var = this.d;
        hw1Var.b3 = null;
        hw1Var.Y2.setVisibility(this.a ? 0 : 4);
        hw1Var.a3.setVisibility(this.b ? 0 : 4);
        hw1Var.Z2.setVisibility(this.c ? 0 : 4);
    }
}
