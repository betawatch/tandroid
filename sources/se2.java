// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class se2 extends AnimatorListenerAdapter {
    public final /* synthetic */ wf2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ ye2 f;

    public se2(ye2 ye2Var, wf2 wf2Var, float f, float f2, float f3, float f4) {
        this.f = ye2Var;
        this.a = wf2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wf2 wf2Var = this.a;
        wf2Var.getTransitionParams().e();
        wf2Var.getPhotoImage().h0(this.b, this.c, this.d, this.e);
        vd2 vd2Var = this.f.P;
        if (vd2Var != null) {
            vd2Var.h.setAlpha(1.0f);
        }
        wf2Var.invalidate();
    }
}
