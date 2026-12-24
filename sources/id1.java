// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class id1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd1 b;

    public /* synthetic */ id1(pd1 pd1Var, byte b) {
        this.a = b;
        this.b = pd1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pd1 pd1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pd1Var.d0 = floatValue;
                pd1Var.b.setAlpha(1.0f - floatValue);
                if (pd1Var.b0 == 3) {
                    pd1Var.c.setAlpha(1.0f - pd1Var.d0);
                }
                pd1Var.w.setAlpha(1.0f - pd1Var.d0);
                pd1Var.y = (pd1Var.d0 * 0.25f) + 0.5f;
                pd1Var.fragmentView.invalidate();
                break;
            default:
                pd1Var.w.invalidate();
                break;
        }
    }
}
