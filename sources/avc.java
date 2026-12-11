// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class avc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bvc b;

    public /* synthetic */ avc(bvc bvcVar, byte b) {
        this.a = b;
        this.b = bvcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bvc bvcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bvcVar.d = intValue;
                bvcVar.e = intValue;
                bvcVar.f = intValue;
                bvcVar.h = intValue;
                bvcVar.n = intValue;
                bvcVar.invalidate();
                break;
            default:
                bvcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bvcVar.d = am.X1(floatValue, bvcVar.G, am.M(56.0f));
                bvcVar.e = am.X1(floatValue, bvcVar.G, am.M(36.0f));
                bvcVar.f = am.X1(floatValue, bvcVar.G, am.M(60.0f));
                bvcVar.h = am.X1(floatValue, bvcVar.G, am.M(36.0f));
                bvcVar.n = am.X1(floatValue, bvcVar.G, am.M(64.0f));
                bvcVar.r = am.X1(floatValue, 0, am.M(50.0f));
                bvcVar.s = am.X1(floatValue, 0, am.M(20.0f));
                bvcVar.w = am.X1(floatValue, 0, 0);
                bvcVar.x = am.X1(floatValue, 0, am.M(-20.0f));
                bvcVar.y = am.X1(floatValue, 0, am.M(-40.0f));
                bvcVar.invalidate();
                break;
        }
    }
}
