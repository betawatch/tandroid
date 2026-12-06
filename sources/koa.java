// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class koa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jpa b;
    public final /* synthetic */ oqa c;

    public /* synthetic */ koa(oqa oqaVar, jpa jpaVar, byte b) {
        this.a = b;
        this.c = oqaVar;
        this.b = jpaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jpa jpaVar = this.b;
        oqa oqaVar = this.c;
        switch (b) {
            case 0:
                oqaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jpaVar.h.invalidate();
                break;
            default:
                oqaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jpaVar.h.invalidate();
                break;
        }
    }
}
