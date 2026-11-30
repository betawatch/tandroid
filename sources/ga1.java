// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na1 b;

    public /* synthetic */ ga1(na1 na1Var, byte b) {
        this.a = b;
        this.b = na1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        na1 na1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                na1Var.a0 = floatValue;
                na1Var.b.setAlpha(1.0f - floatValue);
                if (na1Var.Y == 3) {
                    na1Var.c.setAlpha(1.0f - na1Var.a0);
                }
                na1Var.w.setAlpha(1.0f - na1Var.a0);
                na1Var.y = (na1Var.a0 * 0.25f) + 0.5f;
                na1Var.fragmentView.invalidate();
                break;
            default:
                na1Var.w.invalidate();
                break;
        }
    }
}
