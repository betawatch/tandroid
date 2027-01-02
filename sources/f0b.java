// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f0b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i0b b;

    public /* synthetic */ f0b(i0b i0bVar, byte b) {
        this.a = b;
        this.b = i0bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i0b i0bVar = this.b;
        switch (b) {
            case 0:
                i0bVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i0bVar.invalidate();
                break;
            case 1:
                i0bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                i0bVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i0bVar.invalidate();
                break;
        }
    }
}
