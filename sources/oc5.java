// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ View f;

    public /* synthetic */ oc5(View view, int i, int i2, int i3, int i4, byte b) {
        this.a = b;
        this.f = view;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.e;
        int i2 = this.d;
        int i3 = this.c;
        int i4 = this.b;
        View view = this.f;
        switch (b) {
            case 0:
                pc5 pc5Var = (pc5) view;
                pc5Var.M = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                pc5Var.N = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                pc5Var.G.setColorFilter(new PorterDuffColorFilter(pc5Var.M, PorterDuff.Mode.MULTIPLY));
                pc5Var.F.setColor(pc5Var.M);
                pc5Var.r.setColor(pc5Var.N);
                pc5Var.K.d(yn2.o(pc5Var.N, 38));
                pc5Var.invalidate();
                break;
            case 1:
                ld5 ld5Var = (ld5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld5Var.B0 = yn2.f(floatValue, i4, i3);
                int f = yn2.f(floatValue, i2, i);
                ld5Var.D0 = f;
                ld5Var.T.setColor(f);
                if (ld5Var.S > 0.0f) {
                    ld5Var.invalidate();
                    break;
                }
                break;
            default:
                z4b z4bVar = (z4b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z4bVar.r = yn2.f(floatValue2, i4, i3);
                z4bVar.s = yn2.f(floatValue2, i2, i);
                z4bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{z4bVar.r, z4bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z4bVar.invalidate();
                break;
        }
    }
}
