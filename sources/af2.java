// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class af2 extends AnimatorListenerAdapter {
    public final /* synthetic */ eg2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ gf2 f;

    public af2(gf2 gf2Var, eg2 eg2Var, float f, float f2, float f3, float f4) {
        this.f = gf2Var;
        this.a = eg2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        eg2 eg2Var = this.a;
        eg2Var.getTransitionParams().e();
        eg2Var.getPhotoImage().h0(this.b, this.c, this.d, this.e);
        de2 de2Var = this.f.P;
        if (de2Var != null) {
            de2Var.h.setAlpha(1.0f);
        }
        eg2Var.invalidate();
    }
}
