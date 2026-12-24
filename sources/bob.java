// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bob implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eob b;

    public /* synthetic */ bob(eob eobVar, byte b) {
        this.a = b;
        this.b = eobVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eob eobVar = this.b;
        switch (b) {
            case 0:
                qob qobVar = eobVar.j0;
                qobVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qobVar.V();
                break;
            default:
                qob qobVar2 = eobVar.j0;
                qobVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qobVar2.V();
                break;
        }
    }
}
