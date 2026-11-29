// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ du4(Object obj, float f, float f2, float f3, byte b) {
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
                au4 au4Var = ((ku4) obj).b;
                au4Var.d = f3 * floatValue;
                au4Var.e = f2 * floatValue;
                au4Var.i = floatValue * f;
                break;
            case 1:
                gd5 gd5Var = (gd5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd5Var.z0 = te4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                gd5Var.s0 = f2 * floatValue2;
                gd5Var.t0 = f * floatValue2;
                gd5Var.invalidate();
                break;
            default:
                pnc pncVar = (pnc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pncVar.f1 = te4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                pncVar.Y0 = f2 * floatValue3;
                pncVar.Z0 = f * floatValue3;
                pncVar.s.invalidate();
                break;
        }
    }
}
