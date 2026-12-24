// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uib implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ uib(bjb bjbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = bjbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bjbVar.setScrollY((int) bm.V1(f2, 0.0f, floatValue));
                ajb ajbVar = bjbVar.b0;
                ajbVar.x = bm.V1(f, 0.0f, floatValue);
                ajbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bjbVar.setScrollY((int) bm.V1(f2, Math.min((bjbVar.getMeasuredHeight() - bjbVar.u0) - bm.M(64.0f), bjbVar.r0.getBottom() - bjbVar.getMeasuredHeight()), floatValue2));
                ajb ajbVar2 = bjbVar.b0;
                ajbVar2.x = bm.V1(f, 1.0f, floatValue2);
                ajbVar2.invalidate();
                break;
        }
    }
}
