// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b5b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5b b;

    public /* synthetic */ b5b(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e5b e5bVar = this.b;
        switch (b) {
            case 0:
                e5bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e5bVar.invalidate();
                break;
            case 1:
                e5bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                e5bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e5bVar.invalidate();
                break;
        }
    }
}
