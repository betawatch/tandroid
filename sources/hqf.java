// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class hqf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrf b;

    public /* synthetic */ hqf(wrf wrfVar, byte b) {
        this.a = b;
        this.b = wrfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                wrfVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                wrfVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wrfVar.m1();
                break;
        }
    }
}
