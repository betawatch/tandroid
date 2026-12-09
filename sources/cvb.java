// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cvb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dvb b;

    public /* synthetic */ cvb(dvb dvbVar, byte b) {
        this.a = b;
        this.b = dvbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dvb dvbVar = this.b;
        switch (b) {
            case 0:
                dvbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvbVar.invalidate();
                break;
            case 1:
                dvbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvbVar.invalidate();
                break;
            case 2:
                dvbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvbVar.s = floatValue;
                dvbVar.x = (int) ((dvbVar.h * floatValue) + 0.0f);
                dvbVar.invalidate();
                break;
            default:
                dvbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvbVar.y = dvbVar.r + ((int) Math.ceil((dvbVar.n - r0) * r4));
                dvbVar.invalidate();
                break;
        }
    }
}
