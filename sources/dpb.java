// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dpb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fpb b;

    public /* synthetic */ dpb(fpb fpbVar, byte b) {
        this.a = b;
        this.b = fpbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fpb fpbVar = this.b;
        switch (b) {
            case 0:
                fpbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpbVar.invalidate();
                break;
            case 1:
                fpbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpbVar.invalidate();
                break;
            case 2:
                fpbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpbVar.s = floatValue;
                fpbVar.x = (int) ((fpbVar.h * floatValue) + 0.0f);
                fpbVar.invalidate();
                break;
            default:
                fpbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpbVar.y = fpbVar.r + ((int) Math.ceil((fpbVar.n - r0) * r4));
                fpbVar.invalidate();
                break;
        }
    }
}
