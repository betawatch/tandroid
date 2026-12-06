// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gub implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hub b;

    public /* synthetic */ gub(hub hubVar, byte b) {
        this.a = b;
        this.b = hubVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hub hubVar = this.b;
        switch (b) {
            case 0:
                hubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hubVar.invalidate();
                break;
            case 1:
                hubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hubVar.invalidate();
                break;
            case 2:
                hubVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hubVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hubVar.s = floatValue;
                hubVar.x = (int) ((hubVar.h * floatValue) + 0.0f);
                hubVar.invalidate();
                break;
            default:
                hubVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hubVar.y = hubVar.r + ((int) Math.ceil((hubVar.n - r0) * r4));
                hubVar.invalidate();
                break;
        }
    }
}
