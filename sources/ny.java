// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy b;

    public /* synthetic */ ny(qy qyVar, byte b) {
        this.a = b;
        this.b = qyVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qy qyVar = this.b;
        switch (b) {
            case 0:
                qyVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qyVar.c.invalidate();
                qyVar.u();
                qyVar.r();
                break;
            case 1:
                qyVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qyVar.A();
                qyVar.u();
                qyVar.r();
                break;
            default:
                qyVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!qyVar.n) {
                    qyVar.A();
                }
                qyVar.u();
                qyVar.r();
                break;
        }
    }
}
