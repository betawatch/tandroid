// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cw4(Object obj, float f, float f2, float f3, byte b) {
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
                zv4 zv4Var = ((jw4) obj).b;
                zv4Var.d = f3 * floatValue;
                zv4Var.e = f2 * floatValue;
                zv4Var.i = floatValue * f;
                break;
            case 1:
                pf5 pf5Var = (pf5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf5Var.z0 = tg4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                pf5Var.s0 = f2 * floatValue2;
                pf5Var.t0 = f * floatValue2;
                pf5Var.invalidate();
                break;
            default:
                esc escVar = (esc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                escVar.f1 = tg4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                escVar.Y0 = f2 * floatValue3;
                escVar.Z0 = f * floatValue3;
                escVar.s.invalidate();
                break;
        }
    }
}
