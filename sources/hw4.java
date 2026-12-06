// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hw4(Object obj, float f, float f2, float f3, byte b) {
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
                ew4 ew4Var = ((ow4) obj).b;
                ew4Var.d = f3 * floatValue;
                ew4Var.e = f2 * floatValue;
                ew4Var.i = floatValue * f;
                break;
            case 1:
                vf5 vf5Var = (vf5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf5Var.z0 = xg4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                vf5Var.s0 = f2 * floatValue2;
                vf5Var.t0 = f * floatValue2;
                vf5Var.invalidate();
                break;
            default:
                msc mscVar = (msc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.f1 = xg4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                mscVar.Y0 = f2 * floatValue3;
                mscVar.Z0 = f * floatValue3;
                mscVar.s.invalidate();
                break;
        }
    }
}
