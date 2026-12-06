// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class a9c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c9c b;

    public /* synthetic */ a9c(c9c c9cVar, byte b) {
        this.a = b;
        this.b = c9cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c9c c9cVar = this.b;
        switch (b) {
            case 0:
                c9cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c9cVar.h();
                c9cVar.g();
                break;
            default:
                c9cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                c9cVar.h.invalidate();
                break;
        }
    }
}
