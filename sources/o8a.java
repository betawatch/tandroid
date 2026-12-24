// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o8a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9a b;

    public /* synthetic */ o8a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                f9aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                f9aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                f9aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9aVar.f.requestLayout();
                break;
            default:
                f9aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v4b v4bVar = f9aVar.I;
                if (v4bVar.getTitleTextView() != null) {
                    v4bVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
