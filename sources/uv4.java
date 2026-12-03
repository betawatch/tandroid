// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uv4(Object obj, float f, float f2, float f3, byte b) {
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
                rv4 rv4Var = ((bw4) obj).b;
                rv4Var.d = f3 * floatValue;
                rv4Var.e = f2 * floatValue;
                rv4Var.i = floatValue * f;
                break;
            case 1:
                if5 if5Var = (if5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if5Var.z0 = en4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                if5Var.s0 = f2 * floatValue2;
                if5Var.t0 = f * floatValue2;
                if5Var.invalidate();
                break;
            default:
                qqc qqcVar = (qqc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qqcVar.f1 = en4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                qqcVar.Y0 = f2 * floatValue3;
                qqcVar.Z0 = f * floatValue3;
                qqcVar.s.invalidate();
                break;
        }
    }
}
