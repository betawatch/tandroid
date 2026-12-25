// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f76 implements Animator.AnimatorListener {
    public final /* synthetic */ int H;
    public final /* synthetic */ vo9 I;
    public final /* synthetic */ j76 J;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final vo9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public f76(j76 j76Var, vo9 vo9Var, int i, float f, float f2, float f3, float f4, int i2, vo9 vo9Var2) {
        this.J = j76Var;
        this.H = i2;
        this.I = vo9Var2;
        this.f = i;
        this.e = vo9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new xg0(this, (byte) 6));
        ofFloat.setTarget(vo9Var.a);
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
        vo9 vo9Var = this.I;
        j76 j76Var = this.J;
        if (i <= 0) {
            j76Var.y.a(j76Var.L, vo9Var);
        } else {
            j76Var.a.add(vo9Var.a);
            this.n = true;
            if (i > 0) {
                j76Var.L.post(new d25(j76Var, this, i));
            }
        }
        View view = j76Var.Q;
        View view2 = vo9Var.a;
        if (view == view2 && view2 == view) {
            j76Var.Q = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
