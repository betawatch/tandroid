// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qvf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rvf b;

    public /* synthetic */ qvf(rvf rvfVar, byte b) {
        this.a = b;
        this.b = rvfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rvf rvfVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                rvfVar.d = intValue;
                rvfVar.e = intValue;
                rvfVar.f = intValue;
                rvfVar.h = intValue;
                rvfVar.n = intValue;
                rvfVar.invalidate();
                break;
            default:
                rvfVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rvfVar.d = pm.Y1(floatValue, rvfVar.J, pm.M(56.0f));
                rvfVar.e = pm.Y1(floatValue, rvfVar.J, pm.M(36.0f));
                rvfVar.f = pm.Y1(floatValue, rvfVar.J, pm.M(60.0f));
                rvfVar.h = pm.Y1(floatValue, rvfVar.J, pm.M(36.0f));
                rvfVar.n = pm.Y1(floatValue, rvfVar.J, pm.M(64.0f));
                rvfVar.r = pm.Y1(floatValue, 0, pm.M(50.0f));
                rvfVar.s = pm.Y1(floatValue, 0, pm.M(20.0f));
                rvfVar.w = pm.Y1(floatValue, 0, 0);
                rvfVar.x = pm.Y1(floatValue, 0, pm.M(-20.0f));
                rvfVar.y = pm.Y1(floatValue, 0, pm.M(-40.0f));
                rvfVar.invalidate();
                break;
        }
    }
}
