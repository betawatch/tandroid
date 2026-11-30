// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ep1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ cv1 d;

    public ep1(cv1 cv1Var, boolean z, boolean z2, boolean z3) {
        this.d = cv1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        cv1 cv1Var = this.d;
        cv1Var.b3 = null;
        cv1Var.Y2.setVisibility(this.a ? 0 : 4);
        cv1Var.a3.setVisibility(this.b ? 0 : 4);
        cv1Var.Z2.setVisibility(this.c ? 0 : 4);
    }
}
