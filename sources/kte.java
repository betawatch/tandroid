// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kte implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mte b;

    public /* synthetic */ kte(mte mteVar, byte b) {
        this.a = b;
        this.b = mteVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mte mteVar = this.b;
        switch (b) {
            case 0:
                mteVar.getClass();
                mteVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mteVar.invalidate();
                mteVar.a0.c();
                break;
            case 1:
                mteVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mteVar.invalidate();
                mteVar.a0.c();
                break;
            case 2:
                mteVar.getClass();
                mteVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mteVar.invalidate();
                mteVar.a0.c();
                break;
            case 3:
                mteVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mteVar.invalidate();
                break;
            case 4:
                mteVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mteVar.invalidate();
                break;
            default:
                mteVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mteVar.invalidate();
                break;
        }
    }
}
