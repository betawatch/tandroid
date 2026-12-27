// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dqd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqd b;

    public /* synthetic */ dqd(eqd eqdVar, byte b) {
        this.a = b;
        this.b = eqdVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eqd eqdVar = this.b;
        switch (b) {
            case 0:
                eqdVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqdVar.invalidate();
                break;
            case 1:
                eqdVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqdVar.invalidate();
                break;
            case 2:
                eqdVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqdVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqdVar.s = floatValue;
                eqdVar.x = (int) ((eqdVar.h * floatValue) + 0.0f);
                eqdVar.invalidate();
                break;
            default:
                eqdVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqdVar.y = eqdVar.r + ((int) Math.ceil((eqdVar.n - r0) * r4));
                eqdVar.invalidate();
                break;
        }
    }
}
