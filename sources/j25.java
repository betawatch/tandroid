// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j25 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ j25(Object obj, float f, float f2, float f3, byte b) {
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
                g25 g25Var = ((q25) obj).b;
                g25Var.d = f3 * floatValue;
                g25Var.e = f2 * floatValue;
                g25Var.i = floatValue * f;
                break;
            case 1:
                zn5 zn5Var = (zn5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn5Var.C0 = rl4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                zn5Var.v0 = f2 * floatValue2;
                zn5Var.w0 = f * floatValue2;
                zn5Var.invalidate();
                break;
            default:
                r7d r7dVar = (r7d) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r7dVar.i1 = rl4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                r7dVar.b1 = f2 * floatValue3;
                r7dVar.c1 = f * floatValue3;
                r7dVar.s.invalidate();
                break;
        }
    }
}
