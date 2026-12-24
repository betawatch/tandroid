// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hx4(Object obj, float f, float f2, float f3, byte b) {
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
                ex4 ex4Var = ((ox4) obj).b;
                ex4Var.d = f3 * floatValue;
                ex4Var.e = f2 * floatValue;
                ex4Var.i = floatValue * f;
                break;
            case 1:
                ki5 ki5Var = (ki5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki5Var.z0 = ho4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                ki5Var.s0 = f2 * floatValue2;
                ki5Var.t0 = f * floatValue2;
                ki5Var.invalidate();
                break;
            default:
                hyc hycVar = (hyc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hycVar.f1 = ho4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                hycVar.Y0 = f2 * floatValue3;
                hycVar.Z0 = f * floatValue3;
                hycVar.s.invalidate();
                break;
        }
    }
}
