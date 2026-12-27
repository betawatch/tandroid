// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j5e implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5e b;

    public /* synthetic */ j5e(l5e l5eVar, byte b) {
        this.a = b;
        this.b = l5eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l5e l5eVar = this.b;
        switch (b) {
            case 0:
                l5eVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l5eVar.h();
                l5eVar.g();
                break;
            default:
                l5eVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                l5eVar.h.invalidate();
                break;
        }
    }
}
