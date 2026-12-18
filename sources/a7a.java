// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7a b;

    public /* synthetic */ a7a(r7a r7aVar, byte b) {
        this.a = b;
        this.b = r7aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r7a r7aVar = this.b;
        switch (b) {
            case 0:
                r7aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                r7aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                r7aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r7aVar.f.requestLayout();
                break;
            default:
                r7aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z2b z2bVar = r7aVar.I;
                if (z2bVar.getTitleTextView() != null) {
                    z2bVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
