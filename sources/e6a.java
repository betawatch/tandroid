// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e6a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6a b;

    public /* synthetic */ e6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                h6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.W.i0.invalidate();
                break;
            case 1:
                h6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.W.i0.invalidate();
                break;
            default:
                h6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.W.i0.invalidate();
                break;
        }
    }
}
