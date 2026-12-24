// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cad implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dad b;

    public /* synthetic */ cad(dad dadVar, byte b) {
        this.a = b;
        this.b = dadVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dad dadVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dadVar.d = intValue;
                dadVar.e = intValue;
                dadVar.f = intValue;
                dadVar.h = intValue;
                dadVar.n = intValue;
                dadVar.invalidate();
                break;
            default:
                dadVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dadVar.d = cn.Y1(floatValue, dadVar.J, cn.M(56.0f));
                dadVar.e = cn.Y1(floatValue, dadVar.J, cn.M(36.0f));
                dadVar.f = cn.Y1(floatValue, dadVar.J, cn.M(60.0f));
                dadVar.h = cn.Y1(floatValue, dadVar.J, cn.M(36.0f));
                dadVar.n = cn.Y1(floatValue, dadVar.J, cn.M(64.0f));
                dadVar.r = cn.Y1(floatValue, 0, cn.M(50.0f));
                dadVar.s = cn.Y1(floatValue, 0, cn.M(20.0f));
                dadVar.w = cn.Y1(floatValue, 0, 0);
                dadVar.x = cn.Y1(floatValue, 0, cn.M(-20.0f));
                dadVar.y = cn.Y1(floatValue, 0, cn.M(-40.0f));
                dadVar.invalidate();
                break;
        }
    }
}
