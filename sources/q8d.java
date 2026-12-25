// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class q8d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r8d b;

    public /* synthetic */ q8d(r8d r8dVar, byte b) {
        this.a = b;
        this.b = r8dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r8d r8dVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                r8dVar.d = intValue;
                r8dVar.e = intValue;
                r8dVar.f = intValue;
                r8dVar.h = intValue;
                r8dVar.n = intValue;
                r8dVar.invalidate();
                break;
            default:
                r8dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r8dVar.d = cn.Y1(floatValue, r8dVar.J, cn.M(56.0f));
                r8dVar.e = cn.Y1(floatValue, r8dVar.J, cn.M(36.0f));
                r8dVar.f = cn.Y1(floatValue, r8dVar.J, cn.M(60.0f));
                r8dVar.h = cn.Y1(floatValue, r8dVar.J, cn.M(36.0f));
                r8dVar.n = cn.Y1(floatValue, r8dVar.J, cn.M(64.0f));
                r8dVar.r = cn.Y1(floatValue, 0, cn.M(50.0f));
                r8dVar.s = cn.Y1(floatValue, 0, cn.M(20.0f));
                r8dVar.w = cn.Y1(floatValue, 0, 0);
                r8dVar.x = cn.Y1(floatValue, 0, cn.M(-20.0f));
                r8dVar.y = cn.Y1(floatValue, 0, cn.M(-40.0f));
                r8dVar.invalidate();
                break;
        }
    }
}
