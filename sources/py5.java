// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class py5 implements Animator.AnimatorListener {
    public final /* synthetic */ int E;
    public final /* synthetic */ ue9 F;
    public final /* synthetic */ ty5 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final ue9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public py5(ty5 ty5Var, ue9 ue9Var, int i, float f, float f2, float f3, float f4, int i2, ue9 ue9Var2) {
        this.G = ty5Var;
        this.E = i2;
        this.F = ue9Var2;
        this.f = i;
        this.e = ue9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new af0(this, (byte) 7));
        ofFloat.setTarget(ue9Var.a);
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
        ue9 ue9Var = this.F;
        ty5 ty5Var = this.G;
        if (i <= 0) {
            ty5Var.y.a(ty5Var.I, ue9Var);
        } else {
            ty5Var.a.add(ue9Var.a);
            this.n = true;
            if (i > 0) {
                ty5Var.I.post(new yv4(ty5Var, this, i));
            }
        }
        View view = ty5Var.N;
        View view2 = ue9Var.a;
        if (view == view2 && view2 == view) {
            ty5Var.N = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
