// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nte implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ote b;

    public /* synthetic */ nte(ote oteVar, byte b) {
        this.a = b;
        this.b = oteVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ote oteVar = this.b;
        switch (b) {
            case 0:
                oteVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oteVar.invalidate();
                break;
            case 1:
                oteVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oteVar.invalidate();
                break;
            case 2:
                oteVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oteVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oteVar.s = floatValue;
                oteVar.x = (int) ((oteVar.h * floatValue) + 0.0f);
                oteVar.invalidate();
                break;
            default:
                oteVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oteVar.y = oteVar.r + ((int) Math.ceil((oteVar.n - r0) * r4));
                oteVar.invalidate();
                break;
        }
    }
}
