// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class re2 extends AnimatorListenerAdapter {
    public final /* synthetic */ vf2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ xe2 f;

    public re2(xe2 xe2Var, vf2 vf2Var, float f, float f2, float f3, float f4) {
        this.f = xe2Var;
        this.a = vf2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vf2 vf2Var = this.a;
        vf2Var.getTransitionParams().e();
        vf2Var.getPhotoImage().h0(this.b, this.c, this.d, this.e);
        ud2 ud2Var = this.f.P;
        if (ud2Var != null) {
            ud2Var.h.setAlpha(1.0f);
        }
        vf2Var.invalidate();
    }
}
