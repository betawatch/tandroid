// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ey5 implements Animator.AnimatorListener {
    public final /* synthetic */ int E;
    public final /* synthetic */ pd9 F;
    public final /* synthetic */ iy5 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final pd9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public ey5(iy5 iy5Var, pd9 pd9Var, int i, float f, float f2, float f3, float f4, int i2, pd9 pd9Var2) {
        this.G = iy5Var;
        this.E = i2;
        this.F = pd9Var2;
        this.f = i;
        this.e = pd9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new ze0(this, (byte) 7));
        ofFloat.setTarget(pd9Var.a);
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
        pd9 pd9Var = this.F;
        iy5 iy5Var = this.G;
        if (i <= 0) {
            iy5Var.y.a(iy5Var.I, pd9Var);
        } else {
            iy5Var.a.add(pd9Var.a);
            this.n = true;
            if (i > 0) {
                iy5Var.I.post(new pv4(iy5Var, this, i));
            }
        }
        View view = iy5Var.N;
        View view2 = pd9Var.a;
        if (view == view2 && view2 == view) {
            iy5Var.N = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
