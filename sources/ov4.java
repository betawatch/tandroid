// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ov4(Object obj, float f, float f2, float f3, byte b) {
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
                lv4 lv4Var = ((vv4) obj).b;
                lv4Var.d = f3 * floatValue;
                lv4Var.e = f2 * floatValue;
                lv4Var.i = floatValue * f;
                break;
            case 1:
                jf5 jf5Var = (jf5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jf5Var.C0 = of4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                jf5Var.v0 = f2 * floatValue2;
                jf5Var.w0 = f * floatValue2;
                jf5Var.invalidate();
                break;
            default:
                mtf mtfVar = (mtf) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mtfVar.i1 = of4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                mtfVar.b1 = f2 * floatValue3;
                mtfVar.c1 = f * floatValue3;
                mtfVar.s.invalidate();
                break;
        }
    }
}
