// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mqc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nqc b;

    public /* synthetic */ mqc(nqc nqcVar, byte b) {
        this.a = b;
        this.b = nqcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nqc nqcVar = this.b;
        switch (b) {
            case 0:
                nqcVar.getClass();
                nqcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqcVar.a(nqcVar.S, nqcVar.T);
                break;
            default:
                nqcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqcVar.invalidate();
                break;
        }
    }
}
