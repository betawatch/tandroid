// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class gxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wyc b;

    public /* synthetic */ gxc(wyc wycVar, byte b) {
        this.a = b;
        this.b = wycVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                wycVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                wycVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wycVar.b1();
                break;
        }
    }
}
