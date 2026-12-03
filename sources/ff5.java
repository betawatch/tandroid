// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ if5 b;

    public /* synthetic */ ff5(if5 if5Var, byte b) {
        this.a = b;
        this.b = if5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        if5 if5Var = this.b;
        switch (b) {
            case 0:
                if5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if5Var.invalidate();
                break;
            default:
                if5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if5Var.c = floatValue;
                fd5 fd5Var = if5Var.k0;
                fd5Var.q3.setAlpha(1.0f - floatValue);
                yb5 yb5Var = fd5Var.D1;
                yb5Var.setAlpha((1.0f - fd5Var.P3.c) * (yb5Var.getTag() != null ? 1.0f : 0.0f));
                fd5Var.t1(fd5Var.o2);
                if5Var.j();
                break;
        }
    }
}
