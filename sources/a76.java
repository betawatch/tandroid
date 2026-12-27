// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a76 implements Animator.AnimatorListener {
    public final /* synthetic */ int H;
    public final /* synthetic */ pp9 I;
    public final /* synthetic */ e76 J;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final pp9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public a76(e76 e76Var, pp9 pp9Var, int i, float f, float f2, float f3, float f4, int i2, pp9 pp9Var2) {
        this.J = e76Var;
        this.H = i2;
        this.I = pp9Var2;
        this.f = i;
        this.e = pp9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new ug0(this, (byte) 6));
        ofFloat.setTarget(pp9Var.a);
        ofFloat.addListener(this);
        this.y = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.x) {
            this.e.q(true);
        }
        this.x = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.y = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.w) {
            return;
        }
        int i = this.H;
        pp9 pp9Var = this.I;
        e76 e76Var = this.J;
        if (i <= 0) {
            e76Var.y.a(e76Var.L, pp9Var);
        } else {
            e76Var.a.add(pp9Var.a);
            this.n = true;
            if (i > 0) {
                e76Var.L.post(new z15(e76Var, this, i));
            }
        }
        View view = e76Var.Q;
        View view2 = pp9Var.a;
        if (view == view2 && view2 == view) {
            e76Var.Q = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
