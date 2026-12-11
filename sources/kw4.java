// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kw4(Object obj, float f, float f2, float f3, byte b) {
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
                hw4 hw4Var = ((rw4) obj).b;
                hw4Var.d = f3 * floatValue;
                hw4Var.e = f2 * floatValue;
                hw4Var.i = floatValue * f;
                break;
            case 1:
                zg5 zg5Var = (zg5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg5Var.z0 = ah4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                zg5Var.s0 = f2 * floatValue2;
                zg5Var.t0 = f * floatValue2;
                zg5Var.invalidate();
                break;
            default:
                vsc vscVar = (vsc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vscVar.f1 = ah4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                vscVar.Y0 = f2 * floatValue3;
                vscVar.Z0 = f * floatValue3;
                vscVar.s.invalidate();
                break;
        }
    }
}
