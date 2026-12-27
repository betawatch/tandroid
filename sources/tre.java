// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tre implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ure b;

    public /* synthetic */ tre(ure ureVar, byte b) {
        this.a = b;
        this.b = ureVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ure ureVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ureVar.d = intValue;
                ureVar.e = intValue;
                ureVar.f = intValue;
                ureVar.h = intValue;
                ureVar.n = intValue;
                ureVar.invalidate();
                break;
            default:
                ureVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ureVar.d = an.Y1(floatValue, ureVar.J, an.M(56.0f));
                ureVar.e = an.Y1(floatValue, ureVar.J, an.M(36.0f));
                ureVar.f = an.Y1(floatValue, ureVar.J, an.M(60.0f));
                ureVar.h = an.Y1(floatValue, ureVar.J, an.M(36.0f));
                ureVar.n = an.Y1(floatValue, ureVar.J, an.M(64.0f));
                ureVar.r = an.Y1(floatValue, 0, an.M(50.0f));
                ureVar.s = an.Y1(floatValue, 0, an.M(20.0f));
                ureVar.w = an.Y1(floatValue, 0, 0);
                ureVar.x = an.Y1(floatValue, 0, an.M(-20.0f));
                ureVar.y = an.Y1(floatValue, 0, an.M(-40.0f));
                ureVar.invalidate();
                break;
        }
    }
}
