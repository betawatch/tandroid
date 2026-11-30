// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb5 b;

    public /* synthetic */ cb5(hb5 hb5Var, byte b) {
        this.a = b;
        this.b = hb5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        hb5 hb5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hb5Var.a0 = floatValue;
                hb5Var.b0.setAlpha(floatValue);
                hb5Var.a.invalidate();
                break;
            default:
                db5 db5Var = hb5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !hb5Var.I0) {
                    hb5Var.x0.setAlpha(1.0f);
                    hb5Var.I0 = true;
                    db5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                hb5Var.x0.setRotationY(f);
                db5Var.d.setRotationY(f);
                break;
        }
    }
}
