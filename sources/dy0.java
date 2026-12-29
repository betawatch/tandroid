// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class dy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ix0 c;
    public final /* synthetic */ ny0 d;

    public dy0(ny0 ny0Var, int i, int i2, ix0 ix0Var) {
        this.d = ny0Var;
        this.a = i;
        this.b = i2;
        this.c = ix0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = so2.f(1.0f, this.a, this.b);
        ny0 ny0Var = this.d;
        ny0Var.V = f;
        ny0Var.h();
        my0 my0Var = ny0Var.f;
        my0Var.invalidate();
        ky0 ky0Var = ny0Var.b0;
        ky0Var.setBackgroundColor(ny0Var.V);
        ix0 ix0Var = this.c;
        ix0Var.j(ky0Var, 1.0f);
        ny0Var.a = ix0Var.c(yle.rj);
        my0Var.invalidate();
    }
}
