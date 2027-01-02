// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb1 b;

    public /* synthetic */ ab1(hb1 hb1Var, byte b) {
        this.a = b;
        this.b = hb1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hb1 hb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hb1Var.d0 = floatValue;
                hb1Var.b.setAlpha(1.0f - floatValue);
                if (hb1Var.b0 == 3) {
                    hb1Var.c.setAlpha(1.0f - hb1Var.d0);
                }
                hb1Var.w.setAlpha(1.0f - hb1Var.d0);
                hb1Var.y = (hb1Var.d0 * 0.25f) + 0.5f;
                hb1Var.fragmentView.invalidate();
                break;
            default:
                hb1Var.w.invalidate();
                break;
        }
    }
}
