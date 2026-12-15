// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cx4(Object obj, float f, float f2, float f3, byte b) {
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
                zw4 zw4Var = ((jx4) obj).b;
                zw4Var.d = f3 * floatValue;
                zw4Var.e = f2 * floatValue;
                zw4Var.i = floatValue * f;
                break;
            case 1:
                zh5 zh5Var = (zh5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zh5Var.z0 = jo4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                zh5Var.s0 = f2 * floatValue2;
                zh5Var.t0 = f * floatValue2;
                zh5Var.invalidate();
                break;
            default:
                avc avcVar = (avc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                avcVar.f1 = jo4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                avcVar.Y0 = f2 * floatValue3;
                avcVar.Z0 = f * floatValue3;
                avcVar.s.invalidate();
                break;
        }
    }
}
