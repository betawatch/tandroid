// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gs1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ yx1 d;

    public gs1(yx1 yx1Var, boolean z, boolean z2, boolean z3) {
        this.d = yx1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yx1 yx1Var = this.d;
        yx1Var.f3 = null;
        yx1Var.c3.setVisibility(this.a ? 0 : 4);
        yx1Var.e3.setVisibility(this.b ? 0 : 4);
        yx1Var.d3.setVisibility(this.c ? 0 : 4);
    }
}
