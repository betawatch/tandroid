// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rp1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ku1 d;

    public rp1(ku1 ku1Var, boolean z, boolean z2, boolean z3) {
        this.d = ku1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ku1 ku1Var = this.d;
        ku1Var.f3 = null;
        ku1Var.c3.setVisibility(this.a ? 0 : 4);
        ku1Var.e3.setVisibility(this.b ? 0 : 4);
        ku1Var.d3.setVisibility(this.c ? 0 : 4);
    }
}
