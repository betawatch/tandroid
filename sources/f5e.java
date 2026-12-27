// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5e implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h5e b;

    public /* synthetic */ f5e(h5e h5eVar, byte b) {
        this.a = b;
        this.b = h5eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h5e h5eVar = this.b;
        switch (b) {
            case 0:
                dd ddVar = h5eVar.f;
                ddVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.invalidate();
                break;
            default:
                h5eVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h5eVar.h();
                break;
        }
    }
}
