// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rkc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tkc b;

    public /* synthetic */ rkc(tkc tkcVar, byte b) {
        this.a = b;
        this.b = tkcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tkc tkcVar = this.b;
        switch (b) {
            case 0:
                dd ddVar = tkcVar.f;
                ddVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.invalidate();
                break;
            default:
                tkcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tkcVar.h();
                break;
        }
    }
}
