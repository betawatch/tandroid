// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bb2 extends AnimatorListenerAdapter {
    public final /* synthetic */ ec2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ ib2 f;

    public bb2(ib2 ib2Var, ec2 ec2Var, float f, float f2, float f3, float f4) {
        this.f = ib2Var;
        this.a = ec2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ec2 ec2Var = this.a;
        ec2Var.getTransitionParams().e();
        ec2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        fa2 fa2Var = this.f.P;
        if (fa2Var != null) {
            fa2Var.h.setAlpha(1.0f);
        }
        ec2Var.invalidate();
    }
}
