// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw b;

    public /* synthetic */ ow(rw rwVar, byte b) {
        this.a = b;
        this.b = rwVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rw rwVar = this.b;
        switch (b) {
            case 0:
                rwVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rwVar.c.invalidate();
                rwVar.u();
                rwVar.r();
                break;
            case 1:
                rwVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rwVar.A();
                rwVar.u();
                rwVar.r();
                break;
            default:
                rwVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!rwVar.n) {
                    rwVar.A();
                }
                rwVar.u();
                rwVar.r();
                break;
        }
    }
}
