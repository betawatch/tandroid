// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd1 b;

    public /* synthetic */ cd1(jd1 jd1Var, byte b) {
        this.a = b;
        this.b = jd1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jd1 jd1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jd1Var.d0 = floatValue;
                jd1Var.b.setAlpha(1.0f - floatValue);
                if (jd1Var.b0 == 3) {
                    jd1Var.c.setAlpha(1.0f - jd1Var.d0);
                }
                jd1Var.w.setAlpha(1.0f - jd1Var.d0);
                jd1Var.y = (jd1Var.d0 * 0.25f) + 0.5f;
                jd1Var.fragmentView.invalidate();
                break;
            default:
                jd1Var.w.invalidate();
                break;
        }
    }
}
