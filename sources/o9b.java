// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o9b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v9b b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ o9b(v9b v9bVar, float f, float f2, byte b) {
        this.a = b;
        this.b = v9bVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        v9b v9bVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9bVar.setScrollY((int) gl.S1(f2, 0.0f, floatValue));
                u9b u9bVar = v9bVar.b0;
                u9bVar.x = gl.S1(f, 0.0f, floatValue);
                u9bVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9bVar.setScrollY((int) gl.S1(f2, Math.min((v9bVar.getMeasuredHeight() - v9bVar.u0) - gl.M(64.0f), v9bVar.r0.getBottom() - v9bVar.getMeasuredHeight()), floatValue2));
                u9b u9bVar2 = v9bVar.b0;
                u9bVar2.x = gl.S1(f, 1.0f, floatValue2);
                u9bVar2.invalidate();
                break;
        }
    }
}
