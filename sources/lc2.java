// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ pd2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ rc2 f;

    public lc2(rc2 rc2Var, pd2 pd2Var, float f, float f2, float f3, float f4) {
        this.f = rc2Var;
        this.a = pd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        pd2 pd2Var = this.a;
        pd2Var.getTransitionParams().e();
        pd2Var.getPhotoImage().g0(this.b, this.c, this.d, this.e);
        tb2 tb2Var = this.f.P;
        if (tb2Var != null) {
            tb2Var.h.setAlpha(1.0f);
        }
        pd2Var.invalidate();
    }
}
