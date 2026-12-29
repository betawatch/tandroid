// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lke implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mke b;

    public /* synthetic */ lke(mke mkeVar, byte b) {
        this.a = b;
        this.b = mkeVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mke mkeVar = this.b;
        switch (b) {
            case 0:
                mkeVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkeVar.invalidate();
                break;
            case 1:
                mkeVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkeVar.invalidate();
                break;
            case 2:
                mkeVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkeVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkeVar.s = floatValue;
                mkeVar.x = (int) ((mkeVar.h * floatValue) + 0.0f);
                mkeVar.invalidate();
                break;
            default:
                mkeVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkeVar.y = mkeVar.r + ((int) Math.ceil((mkeVar.n - r0) * r4));
                mkeVar.invalidate();
                break;
        }
    }
}
