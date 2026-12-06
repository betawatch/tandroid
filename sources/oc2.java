// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ qd2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ uc2 f;

    public oc2(uc2 uc2Var, qd2 qd2Var, float f, float f2, float f3, float f4) {
        this.f = uc2Var;
        this.a = qd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        qd2 qd2Var = this.a;
        qd2Var.getTransitionParams().e();
        qd2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        sb2 sb2Var = this.f.P;
        if (sb2Var != null) {
            sb2Var.h.setAlpha(1.0f);
        }
        qd2Var.invalidate();
    }
}
