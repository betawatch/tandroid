// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me5 b;

    public /* synthetic */ je5(me5 me5Var, byte b) {
        this.a = b;
        this.b = me5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        me5 me5Var = this.b;
        switch (b) {
            case 0:
                me5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me5Var.invalidate();
                break;
            default:
                me5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me5Var.c = floatValue;
                jc5 jc5Var = me5Var.k0;
                jc5Var.q3.setAlpha(1.0f - floatValue);
                cb5 cb5Var = jc5Var.D1;
                cb5Var.setAlpha((1.0f - jc5Var.P3.c) * (cb5Var.getTag() != null ? 1.0f : 0.0f));
                jc5Var.t1(jc5Var.o2);
                me5Var.j();
                break;
        }
    }
}
