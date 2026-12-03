// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g8b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j8b b;

    public /* synthetic */ g8b(j8b j8bVar, byte b) {
        this.a = b;
        this.b = j8bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j8b j8bVar = this.b;
        switch (b) {
            case 0:
                j8bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j8bVar.invalidate();
                break;
            case 1:
                j8bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                j8bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j8bVar.invalidate();
                break;
        }
    }
}
