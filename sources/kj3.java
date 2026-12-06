// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ kj3(xl3 xl3Var, float f, byte b) {
        this.a = b;
        this.b = xl3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3Var.f4(f, valueAnimator);
                break;
            default:
                xl3Var.T3(f, valueAnimator);
                break;
        }
    }
}
