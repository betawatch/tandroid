// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class svf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tvf b;

    public /* synthetic */ svf(tvf tvfVar, byte b) {
        this.a = b;
        this.b = tvfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tvf tvfVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tvfVar.d = intValue;
                tvfVar.e = intValue;
                tvfVar.f = intValue;
                tvfVar.h = intValue;
                tvfVar.n = intValue;
                tvfVar.invalidate();
                break;
            default:
                tvfVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tvfVar.d = pm.Y1(floatValue, tvfVar.J, pm.M(56.0f));
                tvfVar.e = pm.Y1(floatValue, tvfVar.J, pm.M(36.0f));
                tvfVar.f = pm.Y1(floatValue, tvfVar.J, pm.M(60.0f));
                tvfVar.h = pm.Y1(floatValue, tvfVar.J, pm.M(36.0f));
                tvfVar.n = pm.Y1(floatValue, tvfVar.J, pm.M(64.0f));
                tvfVar.r = pm.Y1(floatValue, 0, pm.M(50.0f));
                tvfVar.s = pm.Y1(floatValue, 0, pm.M(20.0f));
                tvfVar.w = pm.Y1(floatValue, 0, 0);
                tvfVar.x = pm.Y1(floatValue, 0, pm.M(-20.0f));
                tvfVar.y = pm.Y1(floatValue, 0, pm.M(-40.0f));
                tvfVar.invalidate();
                break;
        }
    }
}
