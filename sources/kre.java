// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kre implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lre b;

    public /* synthetic */ kre(lre lreVar, byte b) {
        this.a = b;
        this.b = lreVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lre lreVar = this.b;
        switch (b) {
            case 0:
                lreVar.getClass();
                lreVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lreVar.a(lreVar.V, lreVar.W);
                break;
            default:
                lreVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lreVar.invalidate();
                break;
        }
    }
}
