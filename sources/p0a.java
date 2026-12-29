// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class p0a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;

    public /* synthetic */ p0a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                d1aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gva gvaVar = d1aVar.I;
                if (gvaVar.getTitleTextView() != null) {
                    gvaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
            case 2:
                d1aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                d1aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d1aVar.f.requestLayout();
                break;
        }
    }
}
