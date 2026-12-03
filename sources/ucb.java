// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                bdbVar.setScrollY((int) pl.T1(f2, 0.0f, floatValue));
                adb adbVar = bdbVar.b0;
                adbVar.x = pl.T1(f, 0.0f, floatValue);
                adbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bdbVar.setScrollY((int) pl.T1(f2, Math.min((bdbVar.getMeasuredHeight() - bdbVar.u0) - pl.M(64.0f), bdbVar.r0.getBottom() - bdbVar.getMeasuredHeight()), floatValue2));
                adb adbVar2 = bdbVar.b0;
                adbVar2.x = pl.T1(f, 1.0f, floatValue2);
                adbVar2.invalidate();
                break;
        }
    }
}
