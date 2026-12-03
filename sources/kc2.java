// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ md2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ qc2 f;

    public kc2(qc2 qc2Var, md2 md2Var, float f, float f2, float f3, float f4) {
        this.f = qc2Var;
        this.a = md2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        md2 md2Var = this.a;
        md2Var.getTransitionParams().e();
        md2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        ob2 ob2Var = this.f.P;
        if (ob2Var != null) {
            ob2Var.h.setAlpha(1.0f);
        }
        md2Var.invalidate();
    }
}
