// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class s5c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t5c b;

    public /* synthetic */ s5c(t5c t5cVar, byte b) {
        this.a = b;
        this.b = t5cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t5c t5cVar = this.b;
        switch (b) {
            case 0:
                t5cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5cVar.invalidate();
                break;
            case 1:
                t5cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5cVar.invalidate();
                break;
            case 2:
                t5cVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5cVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5cVar.s = floatValue;
                t5cVar.x = (int) ((t5cVar.h * floatValue) + 0.0f);
                t5cVar.invalidate();
                break;
            default:
                t5cVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5cVar.y = t5cVar.r + ((int) Math.ceil((t5cVar.n - r0) * r4));
                t5cVar.invalidate();
                break;
        }
    }
}
