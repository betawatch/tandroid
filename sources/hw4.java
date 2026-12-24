// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw4 b;

    public /* synthetic */ hw4(jw4 jw4Var, byte b) {
        this.a = b;
        this.b = jw4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jw4 jw4Var = this.b;
        switch (b) {
            case 0:
                jw4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw4Var.invalidate();
                break;
            case 1:
                jw4Var.getClass();
                jw4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jw4Var.invalidate();
                break;
            default:
                jw4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw4Var.invalidate();
                break;
        }
    }
}
