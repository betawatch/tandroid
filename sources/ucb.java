// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ucb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bdb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ ucb(bdb bdbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = bdbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        bdb bdbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bdbVar.setScrollY((int) ol.S1(f2, 0.0f, floatValue));
                adb adbVar = bdbVar.b0;
                adbVar.x = ol.S1(f, 0.0f, floatValue);
                adbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bdbVar.setScrollY((int) ol.S1(f2, Math.min((bdbVar.getMeasuredHeight() - bdbVar.u0) - ol.M(64.0f), bdbVar.r0.getBottom() - bdbVar.getMeasuredHeight()), floatValue2));
                adb adbVar2 = bdbVar.b0;
                adbVar2.x = ol.S1(f, 1.0f, floatValue2);
                adbVar2.invalidate();
                break;
        }
    }
}
