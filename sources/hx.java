// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx b;

    public /* synthetic */ hx(kx kxVar, byte b) {
        this.a = b;
        this.b = kxVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kx kxVar = this.b;
        switch (b) {
            case 0:
                kxVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kxVar.c.invalidate();
                kxVar.s();
                kxVar.r();
                break;
            case 1:
                kxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kxVar.A();
                kxVar.s();
                kxVar.r();
                break;
            default:
                kxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!kxVar.n) {
                    kxVar.A();
                }
                kxVar.s();
                kxVar.r();
                break;
        }
    }
}
