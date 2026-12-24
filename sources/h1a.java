// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h1a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y1a b;

    public /* synthetic */ h1a(y1a y1aVar, byte b) {
        this.a = b;
        this.b = y1aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y1a y1aVar = this.b;
        switch (b) {
            case 0:
                y1aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                y1aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                y1aVar.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y1aVar.f.requestLayout();
                break;
            default:
                y1aVar.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dxa dxaVar = y1aVar.F;
                if (dxaVar.getTitleTextView() != null) {
                    dxaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
