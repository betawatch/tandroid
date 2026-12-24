// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d3d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4d b;

    public /* synthetic */ d3d(s4d s4dVar, byte b) {
        this.a = b;
        this.b = s4dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s4d s4dVar = this.b;
        switch (b) {
            case 0:
                s4dVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                s4dVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s4dVar.c1();
                break;
        }
    }
}
