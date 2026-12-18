// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bkc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dkc b;

    public /* synthetic */ bkc(dkc dkcVar, byte b) {
        this.a = b;
        this.b = dkcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dkc dkcVar = this.b;
        switch (b) {
            case 0:
                dkcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkcVar.h();
                dkcVar.g();
                break;
            default:
                dkcVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                dkcVar.h.invalidate();
                break;
        }
    }
}
