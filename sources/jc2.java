// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ ld2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ pc2 f;

    public jc2(pc2 pc2Var, ld2 ld2Var, float f, float f2, float f3, float f4) {
        this.f = pc2Var;
        this.a = ld2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ld2 ld2Var = this.a;
        ld2Var.getTransitionParams().e();
        ld2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        nb2 nb2Var = this.f.P;
        if (nb2Var != null) {
            nb2Var.h.setAlpha(1.0f);
        }
        ld2Var.invalidate();
    }
}
