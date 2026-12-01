// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gsc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jsc b;

    public /* synthetic */ gsc(jsc jscVar, byte b) {
        this.a = b;
        this.b = jscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jsc jscVar = this.b;
        switch (b) {
            case 0:
                jscVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jscVar.invalidate();
                break;
            case 1:
                jscVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jscVar.invalidate();
                break;
            case 2:
                jscVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jscVar.invalidate();
                break;
            default:
                jscVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jscVar.invalidate();
                break;
        }
    }
}
