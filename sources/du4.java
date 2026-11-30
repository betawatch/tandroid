// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                od5 od5Var = (od5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                od5Var.z0 = se4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                od5Var.s0 = f2 * floatValue2;
                od5Var.t0 = f * floatValue2;
                od5Var.invalidate();
                break;
            default:
                noc nocVar = (noc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nocVar.f1 = se4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                nocVar.Y0 = f2 * floatValue3;
                nocVar.Z0 = f * floatValue3;
                nocVar.s.invalidate();
                break;
        }
    }
}
