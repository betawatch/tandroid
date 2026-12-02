// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o4a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i6a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ o4a(i6a i6aVar, boolean z, byte b) {
        this.a = b;
        this.b = i6aVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        i6a i6aVar = this.b;
        switch (b) {
            case 0:
                f5a f5aVar = i6aVar.i0;
                v4a v4aVar = i6aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                f5aVar.setAlpha(f);
                f5aVar.setTranslationY(gl.M(8.0f) * floatValue);
                v4aVar.setAlpha(floatValue);
                v4aVar.setTranslationY(gl.M(8.0f) * f);
                i6aVar.k0.setAlpha(v4aVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                i6aVar.k0.setAlpha(i6aVar.j0.getAlpha() * floatValue2);
                break;
        }
    }
}
