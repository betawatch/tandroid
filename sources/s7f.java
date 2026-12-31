// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7f implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u7f b;

    public /* synthetic */ s7f(u7f u7fVar, byte b) {
        this.a = b;
        this.b = u7fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u7f u7fVar = this.b;
        switch (b) {
            case 0:
                bd bdVar = u7fVar.f;
                bdVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                bdVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                bdVar.invalidate();
                break;
            default:
                u7fVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u7fVar.h();
                break;
        }
    }
}
