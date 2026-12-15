// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class swb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ twb b;

    public /* synthetic */ swb(twb twbVar, byte b) {
        this.a = b;
        this.b = twbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        twb twbVar = this.b;
        switch (b) {
            case 0:
                twbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.invalidate();
                break;
            case 1:
                twbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.invalidate();
                break;
            case 2:
                twbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.s = floatValue;
                twbVar.x = (int) ((twbVar.h * floatValue) + 0.0f);
                twbVar.invalidate();
                break;
            default:
                twbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.y = twbVar.r + ((int) Math.ceil((twbVar.n - r0) * r4));
                twbVar.invalidate();
                break;
        }
    }
}
