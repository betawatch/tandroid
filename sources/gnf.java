// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gnf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hnf b;

    public /* synthetic */ gnf(hnf hnfVar, byte b) {
        this.a = b;
        this.b = hnfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hnf hnfVar = this.b;
        switch (b) {
            case 0:
                hnfVar.getClass();
                hnfVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hnfVar.a(hnfVar.V, hnfVar.W);
                break;
            default:
                hnfVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hnfVar.invalidate();
                break;
        }
    }
}
