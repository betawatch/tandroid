// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0a b;

    public /* synthetic */ lz9(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                c0aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                c0aVar.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c0aVar.f.requestLayout();
                break;
            default:
                c0aVar.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bva bvaVar = c0aVar.F;
                if (bvaVar.getTitleTextView() != null) {
                    bvaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
