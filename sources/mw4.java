// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mw4(Object obj, float f, float f2, float f3, byte b) {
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
                jw4 jw4Var = ((tw4) obj).b;
                jw4Var.d = f3 * floatValue;
                jw4Var.e = f2 * floatValue;
                jw4Var.i = floatValue * f;
                break;
            case 1:
                zg5 zg5Var = (zg5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg5Var.z0 = bh4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                zg5Var.s0 = f2 * floatValue2;
                zg5Var.t0 = f * floatValue2;
                zg5Var.invalidate();
                break;
            default:
                etc etcVar = (etc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                etcVar.f1 = bh4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                etcVar.Y0 = f2 * floatValue3;
                etcVar.Z0 = f * floatValue3;
                etcVar.s.invalidate();
                break;
        }
    }
}
