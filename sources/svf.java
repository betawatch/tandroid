// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class svf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uvf b;

    public /* synthetic */ svf(uvf uvfVar, byte b) {
        this.a = b;
        this.b = uvfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uvf uvfVar = this.b;
        switch (b) {
            case 0:
                uvfVar.getClass();
                uvfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                uvfVar.invalidate();
                uvfVar.a0.c();
                break;
            case 1:
                uvfVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uvfVar.invalidate();
                uvfVar.a0.c();
                break;
            case 2:
                uvfVar.getClass();
                uvfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                uvfVar.invalidate();
                uvfVar.a0.c();
                break;
            case 3:
                uvfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                uvfVar.invalidate();
                break;
            case 4:
                uvfVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                uvfVar.invalidate();
                break;
            default:
                uvfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                uvfVar.invalidate();
                break;
        }
    }
}
