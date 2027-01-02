// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rte implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ste b;

    public /* synthetic */ rte(ste steVar, byte b) {
        this.a = b;
        this.b = steVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ste steVar = this.b;
        switch (b) {
            case 0:
                steVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                steVar.invalidate();
                break;
            case 1:
                steVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                steVar.invalidate();
                break;
            case 2:
                steVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                steVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                steVar.s = floatValue;
                steVar.x = (int) ((steVar.h * floatValue) + 0.0f);
                steVar.invalidate();
                break;
            default:
                steVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                steVar.y = steVar.r + ((int) Math.ceil((steVar.n - r0) * r4));
                steVar.invalidate();
                break;
        }
    }
}
