// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oze implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qze b;

    public /* synthetic */ oze(qze qzeVar, byte b) {
        this.a = b;
        this.b = qzeVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qze qzeVar = this.b;
        switch (b) {
            case 0:
                qzeVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qzeVar.h();
                qzeVar.g();
                break;
            default:
                qzeVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                qzeVar.h.invalidate();
                break;
        }
    }
}
