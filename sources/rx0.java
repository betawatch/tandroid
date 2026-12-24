// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class rx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ww0 c;
    public final /* synthetic */ by0 d;

    public rx0(by0 by0Var, int i, int i2, ww0 ww0Var) {
        this.d = by0Var;
        this.a = i;
        this.b = i2;
        this.c = ww0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = fp2.f(1.0f, this.a, this.b);
        by0 by0Var = this.d;
        by0Var.S = f;
        by0Var.i();
        ay0 ay0Var = by0Var.f;
        ay0Var.invalidate();
        yx0 yx0Var = by0Var.Y;
        yx0Var.setBackgroundColor(by0Var.S);
        ww0 ww0Var = this.c;
        ww0Var.b(yx0Var, 1.0f);
        by0Var.a = ww0Var.a(p0c.rj);
        ay0Var.invalidate();
    }
}
