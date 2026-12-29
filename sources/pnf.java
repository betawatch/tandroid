// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pnf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qnf b;

    public /* synthetic */ pnf(qnf qnfVar, byte b) {
        this.a = b;
        this.b = qnfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qnf qnfVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qnfVar.d = intValue;
                qnfVar.e = intValue;
                qnfVar.f = intValue;
                qnfVar.h = intValue;
                qnfVar.n = intValue;
                qnfVar.invalidate();
                break;
            default:
                qnfVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qnfVar.d = nm.Y1(floatValue, qnfVar.J, nm.M(56.0f));
                qnfVar.e = nm.Y1(floatValue, qnfVar.J, nm.M(36.0f));
                qnfVar.f = nm.Y1(floatValue, qnfVar.J, nm.M(60.0f));
                qnfVar.h = nm.Y1(floatValue, qnfVar.J, nm.M(36.0f));
                qnfVar.n = nm.Y1(floatValue, qnfVar.J, nm.M(64.0f));
                qnfVar.r = nm.Y1(floatValue, 0, nm.M(50.0f));
                qnfVar.s = nm.Y1(floatValue, 0, nm.M(20.0f));
                qnfVar.w = nm.Y1(floatValue, 0, 0);
                qnfVar.x = nm.Y1(floatValue, 0, nm.M(-20.0f));
                qnfVar.y = nm.Y1(floatValue, 0, nm.M(-40.0f));
                qnfVar.invalidate();
                break;
        }
    }
}
