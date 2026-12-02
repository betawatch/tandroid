// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class asc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bsc b;

    public /* synthetic */ asc(bsc bscVar, byte b) {
        this.a = b;
        this.b = bscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bsc bscVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bscVar.d = intValue;
                bscVar.e = intValue;
                bscVar.f = intValue;
                bscVar.h = intValue;
                bscVar.n = intValue;
                bscVar.invalidate();
                break;
            default:
                bscVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bscVar.d = gl.V1(floatValue, bscVar.G, gl.M(56.0f));
                bscVar.e = gl.V1(floatValue, bscVar.G, gl.M(36.0f));
                bscVar.f = gl.V1(floatValue, bscVar.G, gl.M(60.0f));
                bscVar.h = gl.V1(floatValue, bscVar.G, gl.M(36.0f));
                bscVar.n = gl.V1(floatValue, bscVar.G, gl.M(64.0f));
                bscVar.r = gl.V1(floatValue, 0, gl.M(50.0f));
                bscVar.s = gl.V1(floatValue, 0, gl.M(20.0f));
                bscVar.w = gl.V1(floatValue, 0, 0);
                bscVar.x = gl.V1(floatValue, 0, gl.M(-20.0f));
                bscVar.y = gl.V1(floatValue, 0, gl.M(-40.0f));
                bscVar.invalidate();
                break;
        }
    }
}
