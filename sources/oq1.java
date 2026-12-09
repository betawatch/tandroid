// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kw1 d;

    public oq1(kw1 kw1Var, boolean z, boolean z2, boolean z3) {
        this.d = kw1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kw1 kw1Var = this.d;
        kw1Var.b3 = null;
        kw1Var.Y2.setVisibility(this.a ? 0 : 4);
        kw1Var.a3.setVisibility(this.b ? 0 : 4);
        kw1Var.Z2.setVisibility(this.c ? 0 : 4);
    }
}
