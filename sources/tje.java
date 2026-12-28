// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tje implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vje b;

    public /* synthetic */ tje(vje vjeVar, byte b) {
        this.a = b;
        this.b = vjeVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vje vjeVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vjeVar.a.setStyleMorphProgress(floatValue);
                vjeVar.x = floatValue;
                vjeVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vjeVar.s = floatValue2;
                vjeVar.x = floatValue2;
                vjeVar.requestLayout();
                vjeVar.invalidate();
                break;
        }
    }
}
