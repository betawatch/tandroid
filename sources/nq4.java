// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq4 b;

    public /* synthetic */ nq4(pq4 pq4Var, byte b) {
        this.a = b;
        this.b = pq4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pq4 pq4Var = this.b;
        switch (b) {
            case 0:
                pq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pq4Var.invalidate();
                break;
            case 1:
                pq4Var.getClass();
                pq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                pq4Var.invalidate();
                break;
            default:
                pq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pq4Var.invalidate();
                break;
        }
    }
}
