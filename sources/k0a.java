// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n0a b;

    public /* synthetic */ k0a(n0a n0aVar, byte b) {
        this.a = b;
        this.b = n0aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n0a n0aVar = this.b;
        switch (b) {
            case 0:
                n0aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n0aVar.a0.l0.invalidate();
                break;
            case 1:
                n0aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n0aVar.a0.l0.invalidate();
                break;
            default:
                n0aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n0aVar.a0.l0.invalidate();
                break;
        }
    }
}
