// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ia2 extends AnimatorListenerAdapter {
    public final /* synthetic */ nb2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ oa2 f;

    public ia2(oa2 oa2Var, nb2 nb2Var, float f, float f2, float f3, float f4) {
        this.f = oa2Var;
        this.a = nb2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nb2 nb2Var = this.a;
        nb2Var.getTransitionParams().e();
        nb2Var.getPhotoImage().g0(this.b, this.c, this.d, this.e);
        q92 q92Var = this.f.P;
        if (q92Var != null) {
            q92Var.h.setAlpha(1.0f);
        }
        nb2Var.invalidate();
    }
}
