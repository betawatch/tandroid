// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
