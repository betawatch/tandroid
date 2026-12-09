// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ vd2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ zc2 f;

    public tc2(zc2 zc2Var, vd2 vd2Var, float f, float f2, float f3, float f4) {
        this.f = zc2Var;
        this.a = vd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vd2 vd2Var = this.a;
        vd2Var.getTransitionParams().e();
        vd2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        xb2 xb2Var = this.f.P;
        if (xb2Var != null) {
            xb2Var.h.setAlpha(1.0f);
        }
        vd2Var.invalidate();
    }
}
