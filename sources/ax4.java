// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ax4(Object obj, float f, float f2, float f3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        float f3 = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xw4 xw4Var = ((hx4) obj).b;
                xw4Var.d = f3 * floatValue;
                xw4Var.e = f2 * floatValue;
                xw4Var.i = floatValue * f;
                break;
            case 1:
                xh5 xh5Var = (xh5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh5Var.z0 = jo4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                xh5Var.s0 = f2 * floatValue2;
                xh5Var.t0 = f * floatValue2;
                xh5Var.invalidate();
                break;
            default:
                yuc yucVar = (yuc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yucVar.f1 = jo4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                yucVar.Y0 = f2 * floatValue3;
                yucVar.Z0 = f * floatValue3;
                yucVar.s.invalidate();
                break;
        }
    }
}
