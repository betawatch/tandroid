// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ yv1 d;

    public rq1(yv1 yv1Var, boolean z, boolean z2, boolean z3) {
        this.d = yv1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yv1 yv1Var = this.d;
        yv1Var.f3 = null;
        yv1Var.c3.setVisibility(this.a ? 0 : 4);
        yv1Var.e3.setVisibility(this.b ? 0 : 4);
        yv1Var.d3.setVisibility(this.c ? 0 : 4);
    }
}
