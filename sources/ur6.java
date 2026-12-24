// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ev6 b;

    public /* synthetic */ ur6(ev6 ev6Var, byte b) {
        this.a = b;
        this.b = ev6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ev6 ev6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ev6Var.c.setAlpha(floatValue);
                ev6Var.c.setTranslationY((1.0f - floatValue) * cn.M(230.0f));
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ev6Var.c.setAlpha(floatValue2);
                ev6Var.c.setTranslationY((1.0f - floatValue2) * cn.M(230.0f));
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                ev6Var.Z.setScaleX(f);
                ev6Var.Z.setScaleY(f);
                ev6Var.Z.setAlpha(floatValue3);
                break;
        }
    }
}
