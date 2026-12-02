// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class msc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsc b;

    public /* synthetic */ msc(nsc nscVar, byte b) {
        this.a = b;
        this.b = nscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nsc nscVar = this.b;
        switch (b) {
            case 0:
                nscVar.getClass();
                nscVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nscVar.a(nscVar.S, nscVar.T);
                break;
            default:
                nscVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nscVar.invalidate();
                break;
        }
    }
}
