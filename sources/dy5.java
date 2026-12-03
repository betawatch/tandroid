// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dy5 implements Animator.AnimatorListener {
    public final /* synthetic */ int E;
    public final /* synthetic */ od9 F;
    public final /* synthetic */ hy5 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final od9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public dy5(hy5 hy5Var, od9 od9Var, int i, float f, float f2, float f3, float f4, int i2, od9 od9Var2) {
        this.G = hy5Var;
        this.E = i2;
        this.F = od9Var2;
        this.f = i;
        this.e = od9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new ze0(this, (byte) 7));
        ofFloat.setTarget(od9Var.a);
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
        int i = this.E;
        od9 od9Var = this.F;
        hy5 hy5Var = this.G;
        if (i <= 0) {
            hy5Var.y.a(hy5Var.I, od9Var);
        } else {
            hy5Var.a.add(od9Var.a);
            this.n = true;
            if (i > 0) {
                hy5Var.I.post(new ov4(hy5Var, this, i));
            }
        }
        View view = hy5Var.N;
        View view2 = od9Var.a;
        if (view == view2 && view2 == view) {
            hy5Var.N = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
