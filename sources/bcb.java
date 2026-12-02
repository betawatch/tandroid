// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bcb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ icb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ bcb(icb icbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = icbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                icbVar.setScrollY((int) gl.S1(f2, 0.0f, floatValue));
                hcb hcbVar = icbVar.b0;
                hcbVar.x = gl.S1(f, 0.0f, floatValue);
                hcbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                icbVar.setScrollY((int) gl.S1(f2, Math.min((icbVar.getMeasuredHeight() - icbVar.u0) - gl.M(64.0f), icbVar.r0.getBottom() - icbVar.getMeasuredHeight()), floatValue2));
                hcb hcbVar2 = icbVar.b0;
                hcbVar2.x = gl.S1(f, 1.0f, floatValue2);
                hcbVar2.invalidate();
                break;
        }
    }
}
