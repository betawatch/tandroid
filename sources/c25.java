// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c25 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ c25(Object obj, float f, float f2, float f3, byte b) {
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
                z15 z15Var = ((j25) obj).b;
                z15Var.d = f3 * floatValue;
                z15Var.e = f2 * floatValue;
                z15Var.i = floatValue * f;
                break;
            case 1:
                on5 on5Var = (on5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on5Var.C0 = jl4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                on5Var.v0 = f2 * floatValue2;
                on5Var.w0 = f * floatValue2;
                on5Var.invalidate();
                break;
            default:
                jpe jpeVar = (jpe) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jpeVar.i1 = jl4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                jpeVar.b1 = f2 * floatValue3;
                jpeVar.c1 = f * floatValue3;
                jpeVar.s.invalidate();
                break;
        }
    }
}
