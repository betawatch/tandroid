// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dy4(Object obj, float f, float f2, float f3, byte b) {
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
                ay4 ay4Var = ((ky4) obj).b;
                ay4Var.d = f3 * floatValue;
                ay4Var.e = f2 * floatValue;
                ay4Var.i = floatValue * f;
                break;
            case 1:
                fi5 fi5Var = (fi5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi5Var.C0 = rh4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                fi5Var.v0 = f2 * floatValue2;
                fi5Var.w0 = f * floatValue2;
                fi5Var.invalidate();
                break;
            default:
                lhf lhfVar = (lhf) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lhfVar.i1 = rh4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                lhfVar.b1 = f2 * floatValue3;
                lhfVar.c1 = f * floatValue3;
                lhfVar.s.invalidate();
                break;
        }
    }
}
