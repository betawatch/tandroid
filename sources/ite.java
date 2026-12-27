// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ite implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jte b;

    public /* synthetic */ ite(jte jteVar, byte b) {
        this.a = b;
        this.b = jteVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jte jteVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jteVar.d = intValue;
                jteVar.e = intValue;
                jteVar.f = intValue;
                jteVar.h = intValue;
                jteVar.n = intValue;
                jteVar.invalidate();
                break;
            default:
                jteVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jteVar.d = an.Y1(floatValue, jteVar.J, an.M(56.0f));
                jteVar.e = an.Y1(floatValue, jteVar.J, an.M(36.0f));
                jteVar.f = an.Y1(floatValue, jteVar.J, an.M(60.0f));
                jteVar.h = an.Y1(floatValue, jteVar.J, an.M(36.0f));
                jteVar.n = an.Y1(floatValue, jteVar.J, an.M(64.0f));
                jteVar.r = an.Y1(floatValue, 0, an.M(50.0f));
                jteVar.s = an.Y1(floatValue, 0, an.M(20.0f));
                jteVar.w = an.Y1(floatValue, 0, 0);
                jteVar.x = an.Y1(floatValue, 0, an.M(-20.0f));
                jteVar.y = an.Y1(floatValue, 0, an.M(-40.0f));
                jteVar.invalidate();
                break;
        }
    }
}
