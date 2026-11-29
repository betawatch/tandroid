// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd5 b;

    public /* synthetic */ dd5(gd5 gd5Var, byte b) {
        this.a = b;
        this.b = gd5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gd5 gd5Var = this.b;
        switch (b) {
            case 0:
                gd5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd5Var.invalidate();
                break;
            default:
                gd5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd5Var.c = floatValue;
                db5 db5Var = gd5Var.k0;
                db5Var.u3.setAlpha(1.0f - floatValue);
                w95 w95Var = db5Var.H1;
                w95Var.setAlpha((1.0f - db5Var.T3.c) * (w95Var.getTag() != null ? 1.0f : 0.0f));
                db5Var.z1(db5Var.s2);
                gd5Var.j();
                break;
        }
    }
}
