// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ruc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ suc b;

    public /* synthetic */ ruc(suc sucVar, byte b) {
        this.a = b;
        this.b = sucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        suc sucVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sucVar.d = intValue;
                sucVar.e = intValue;
                sucVar.f = intValue;
                sucVar.h = intValue;
                sucVar.n = intValue;
                sucVar.invalidate();
                break;
            default:
                sucVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sucVar.d = ul.W1(floatValue, sucVar.G, ul.M(56.0f));
                sucVar.e = ul.W1(floatValue, sucVar.G, ul.M(36.0f));
                sucVar.f = ul.W1(floatValue, sucVar.G, ul.M(60.0f));
                sucVar.h = ul.W1(floatValue, sucVar.G, ul.M(36.0f));
                sucVar.n = ul.W1(floatValue, sucVar.G, ul.M(64.0f));
                sucVar.r = ul.W1(floatValue, 0, ul.M(50.0f));
                sucVar.s = ul.W1(floatValue, 0, ul.M(20.0f));
                sucVar.w = ul.W1(floatValue, 0, 0);
                sucVar.x = ul.W1(floatValue, 0, ul.M(-20.0f));
                sucVar.y = ul.W1(floatValue, 0, ul.M(-40.0f));
                sucVar.invalidate();
                break;
        }
    }
}
