// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ey4(Object obj, float f, float f2, float f3, byte b) {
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
                by4 by4Var = ((ly4) obj).b;
                by4Var.d = f3 * floatValue;
                by4Var.e = f2 * floatValue;
                by4Var.i = floatValue * f;
                break;
            case 1:
                hi5 hi5Var = (hi5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hi5Var.C0 = sh4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                hi5Var.v0 = f2 * floatValue2;
                hi5Var.w0 = f * floatValue2;
                hi5Var.invalidate();
                break;
            default:
                jlf jlfVar = (jlf) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jlfVar.i1 = sh4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                jlfVar.b1 = f2 * floatValue3;
                jlfVar.c1 = f * floatValue3;
                jlfVar.s.invalidate();
                break;
        }
    }
}
