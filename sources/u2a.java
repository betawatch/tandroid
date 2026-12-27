// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u2a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x2a b;

    public /* synthetic */ u2a(x2a x2aVar, byte b) {
        this.a = b;
        this.b = x2aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x2a x2aVar = this.b;
        switch (b) {
            case 0:
                x2aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x2aVar.g();
                break;
            default:
                x2aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x2aVar.g();
                break;
        }
    }
}
