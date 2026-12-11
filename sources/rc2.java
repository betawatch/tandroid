// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ td2 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ xc2 f;

    public rc2(xc2 xc2Var, td2 td2Var, float f, float f2, float f3, float f4) {
        this.f = xc2Var;
        this.a = td2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        td2 td2Var = this.a;
        td2Var.getTransitionParams().e();
        td2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        vb2 vb2Var = this.f.P;
        if (vb2Var != null) {
            vb2Var.h.setAlpha(1.0f);
        }
        td2Var.invalidate();
    }
}
