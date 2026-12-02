// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class msb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsb b;

    public /* synthetic */ msb(nsb nsbVar, byte b) {
        this.a = b;
        this.b = nsbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nsb nsbVar = this.b;
        switch (b) {
            case 0:
                nsbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsbVar.invalidate();
                break;
            case 1:
                nsbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsbVar.invalidate();
                break;
            case 2:
                nsbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsbVar.s = floatValue;
                nsbVar.x = (int) ((nsbVar.h * floatValue) + 0.0f);
                nsbVar.invalidate();
                break;
            default:
                nsbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsbVar.y = nsbVar.r + ((int) Math.ceil((nsbVar.n - r0) * r4));
                nsbVar.invalidate();
                break;
        }
    }
}
