// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd1 b;

    public /* synthetic */ gd1(nd1 nd1Var, byte b) {
        this.a = b;
        this.b = nd1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nd1 nd1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nd1Var.d0 = floatValue;
                nd1Var.b.setAlpha(1.0f - floatValue);
                if (nd1Var.b0 == 3) {
                    nd1Var.c.setAlpha(1.0f - nd1Var.d0);
                }
                nd1Var.w.setAlpha(1.0f - nd1Var.d0);
                nd1Var.y = (nd1Var.d0 * 0.25f) + 0.5f;
                nd1Var.fragmentView.invalidate();
                break;
            default:
                nd1Var.w.invalidate();
                break;
        }
    }
}
