// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class acb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hcb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ acb(hcb hcbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = hcbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        hcb hcbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hcbVar.setScrollY((int) gl.S1(f2, 0.0f, floatValue));
                gcb gcbVar = hcbVar.b0;
                gcbVar.x = gl.S1(f, 0.0f, floatValue);
                gcbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hcbVar.setScrollY((int) gl.S1(f2, Math.min((hcbVar.getMeasuredHeight() - hcbVar.u0) - gl.M(64.0f), hcbVar.r0.getBottom() - hcbVar.getMeasuredHeight()), floatValue2));
                gcb gcbVar2 = hcbVar.b0;
                gcbVar2.x = gl.S1(f, 1.0f, floatValue2);
                gcbVar2.invalidate();
                break;
        }
    }
}
