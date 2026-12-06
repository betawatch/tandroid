// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cab implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fab b;

    public /* synthetic */ cab(fab fabVar, byte b) {
        this.a = b;
        this.b = fabVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fab fabVar = this.b;
        switch (b) {
            case 0:
                fabVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fabVar.invalidate();
                break;
            case 1:
                fabVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                fabVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fabVar.invalidate();
                break;
        }
    }
}
