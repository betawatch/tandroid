// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy9 b;

    public /* synthetic */ qx9(hy9 hy9Var, byte b) {
        this.a = b;
        this.b = hy9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hy9 hy9Var = this.b;
        switch (b) {
            case 0:
                hy9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                hy9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                hy9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy9Var.f.requestLayout();
                break;
            default:
                hy9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ata ataVar = hy9Var.F;
                if (ataVar.getTitleTextView() != null) {
                    ataVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
