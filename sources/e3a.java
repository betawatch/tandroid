// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e3a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3a b;

    public /* synthetic */ e3a(h3a h3aVar, byte b) {
        this.a = b;
        this.b = h3aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                h3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h3aVar.W.i0.invalidate();
                break;
            case 1:
                h3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h3aVar.W.i0.invalidate();
                break;
            default:
                h3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h3aVar.W.i0.invalidate();
                break;
        }
    }
}
