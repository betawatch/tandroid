// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ od2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ qc2 f;

    public kc2(qc2 qc2Var, od2 od2Var, float f, float f2, float f3, float f4) {
        this.f = qc2Var;
        this.a = od2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        od2 od2Var = this.a;
        od2Var.getTransitionParams().e();
        od2Var.getPhotoImage().g0(this.b, this.c, this.d, this.e);
        sb2 sb2Var = this.f.P;
        if (sb2Var != null) {
            sb2Var.h.setAlpha(1.0f);
        }
        od2Var.invalidate();
    }
}
