// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uod implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vod b;

    public /* synthetic */ uod(vod vodVar, byte b) {
        this.a = b;
        this.b = vodVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vod vodVar = this.b;
        switch (b) {
            case 0:
                vodVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vodVar.invalidate();
                break;
            case 1:
                vodVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vodVar.invalidate();
                break;
            case 2:
                vodVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vodVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vodVar.s = floatValue;
                vodVar.x = (int) ((vodVar.h * floatValue) + 0.0f);
                vodVar.invalidate();
                break;
            default:
                vodVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vodVar.y = vodVar.r + ((int) Math.ceil((vodVar.n - r0) * r4));
                vodVar.invalidate();
                break;
        }
    }
}
