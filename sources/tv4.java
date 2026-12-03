// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tv4(Object obj, float f, float f2, float f3, byte b) {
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
                qv4 qv4Var = ((aw4) obj).b;
                qv4Var.d = f3 * floatValue;
                qv4Var.e = f2 * floatValue;
                qv4Var.i = floatValue * f;
                break;
            case 1:
                hf5 hf5Var = (hf5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf5Var.z0 = jg4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                hf5Var.s0 = f2 * floatValue2;
                hf5Var.t0 = f * floatValue2;
                hf5Var.invalidate();
                break;
            default:
                qqc qqcVar = (qqc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qqcVar.f1 = jg4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                qqcVar.Y0 = f2 * floatValue3;
                qqcVar.Z0 = f * floatValue3;
                qqcVar.s.invalidate();
                break;
        }
    }
}
