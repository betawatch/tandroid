// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
