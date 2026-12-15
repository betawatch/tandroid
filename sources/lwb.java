// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lwb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwb b;

    public /* synthetic */ lwb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mwb mwbVar = this.b;
        switch (b) {
            case 0:
                mwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.invalidate();
                break;
            case 1:
                mwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.invalidate();
                break;
            case 2:
                mwbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.s = floatValue;
                mwbVar.x = (int) ((mwbVar.h * floatValue) + 0.0f);
                mwbVar.invalidate();
                break;
            default:
                mwbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.y = mwbVar.r + ((int) Math.ceil((mwbVar.n - r0) * r4));
                mwbVar.invalidate();
                break;
        }
    }
}
