// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sb1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb1 b;

    public /* synthetic */ sb1(zb1 zb1Var, byte b) {
        this.a = b;
        this.b = zb1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zb1 zb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zb1Var.a0 = floatValue;
                zb1Var.b.setAlpha(1.0f - floatValue);
                if (zb1Var.Y == 3) {
                    zb1Var.c.setAlpha(1.0f - zb1Var.a0);
                }
                zb1Var.w.setAlpha(1.0f - zb1Var.a0);
                zb1Var.y = (zb1Var.a0 * 0.25f) + 0.5f;
                zb1Var.fragmentView.invalidate();
                break;
            default:
                zb1Var.w.invalidate();
                break;
        }
    }
}
