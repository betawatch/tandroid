// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cb2 extends AnimatorListenerAdapter {
    public final /* synthetic */ fc2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ jb2 f;

    public cb2(jb2 jb2Var, fc2 fc2Var, float f, float f2, float f3, float f4) {
        this.f = jb2Var;
        this.a = fc2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        fc2 fc2Var = this.a;
        fc2Var.getTransitionParams().e();
        fc2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        ga2 ga2Var = this.f.P;
        if (ga2Var != null) {
            ga2Var.h.setAlpha(1.0f);
        }
        fc2Var.invalidate();
    }
}
