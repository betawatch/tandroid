// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k2a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n2a b;

    public /* synthetic */ k2a(n2a n2aVar, byte b) {
        this.a = b;
        this.b = n2aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n2a n2aVar = this.b;
        switch (b) {
            case 0:
                n2aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n2aVar.g();
                break;
            default:
                n2aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n2aVar.g();
                break;
        }
    }
}
