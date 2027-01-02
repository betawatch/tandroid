// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ut4(Object obj, float f, float f2, float f3, byte b) {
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
                rt4 rt4Var = ((bu4) obj).b;
                rt4Var.d = f3 * floatValue;
                rt4Var.e = f2 * floatValue;
                rt4Var.i = floatValue * f;
                break;
            case 1:
                nd5 nd5Var = (nd5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nd5Var.C0 = vd4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                nd5Var.v0 = f2 * floatValue2;
                nd5Var.w0 = f * floatValue2;
                nd5Var.invalidate();
                break;
            default:
                ktf ktfVar = (ktf) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ktfVar.i1 = vd4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                ktfVar.b1 = f2 * floatValue3;
                ktfVar.c1 = f * floatValue3;
                ktfVar.s.invalidate();
                break;
        }
    }
}
