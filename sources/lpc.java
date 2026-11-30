// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lpc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mpc b;

    public /* synthetic */ lpc(mpc mpcVar, byte b) {
        this.a = b;
        this.b = mpcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mpc mpcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mpcVar.d = intValue;
                mpcVar.e = intValue;
                mpcVar.f = intValue;
                mpcVar.h = intValue;
                mpcVar.n = intValue;
                mpcVar.invalidate();
                break;
            default:
                mpcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mpcVar.d = gl.V1(floatValue, mpcVar.G, gl.M(56.0f));
                mpcVar.e = gl.V1(floatValue, mpcVar.G, gl.M(36.0f));
                mpcVar.f = gl.V1(floatValue, mpcVar.G, gl.M(60.0f));
                mpcVar.h = gl.V1(floatValue, mpcVar.G, gl.M(36.0f));
                mpcVar.n = gl.V1(floatValue, mpcVar.G, gl.M(64.0f));
                mpcVar.r = gl.V1(floatValue, 0, gl.M(50.0f));
                mpcVar.s = gl.V1(floatValue, 0, gl.M(20.0f));
                mpcVar.w = gl.V1(floatValue, 0, 0);
                mpcVar.x = gl.V1(floatValue, 0, gl.M(-20.0f));
                mpcVar.y = gl.V1(floatValue, 0, gl.M(-40.0f));
                mpcVar.invalidate();
                break;
        }
    }
}
