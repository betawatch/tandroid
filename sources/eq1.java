// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class eq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ cw1 d;

    public eq1(cw1 cw1Var, boolean z, boolean z2, boolean z3) {
        this.d = cw1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        cw1 cw1Var = this.d;
        cw1Var.b3 = null;
        cw1Var.Y2.setVisibility(this.a ? 0 : 4);
        cw1Var.a3.setVisibility(this.b ? 0 : 4);
        cw1Var.Z2.setVisibility(this.c ? 0 : 4);
    }
}
