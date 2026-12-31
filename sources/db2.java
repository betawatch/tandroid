// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class db2 extends AnimatorListenerAdapter {
    public final /* synthetic */ hc2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ jb2 f;

    public db2(jb2 jb2Var, hc2 hc2Var, float f, float f2, float f3, float f4) {
        this.f = jb2Var;
        this.a = hc2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hc2 hc2Var = this.a;
        hc2Var.getTransitionParams().e();
        hc2Var.getPhotoImage().g0(this.b, this.c, this.d, this.e);
        la2 la2Var = this.f.P;
        if (la2Var != null) {
            la2Var.h.setAlpha(1.0f);
        }
        hc2Var.invalidate();
    }
}
