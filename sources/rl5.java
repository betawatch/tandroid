// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rl5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ View f;

    public /* synthetic */ rl5(View view, int i, int i2, int i3, int i4, byte b) {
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
                sl5 sl5Var = (sl5) view;
                sl5Var.P = fr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                sl5Var.Q = fr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                sl5Var.J.setColorFilter(new PorterDuffColorFilter(sl5Var.P, PorterDuff.Mode.MULTIPLY));
                sl5Var.I.setColor(sl5Var.P);
                sl5Var.r.setColor(sl5Var.Q);
                sl5Var.N.d(fr2.p(sl5Var.Q, 38));
                sl5Var.invalidate();
                break;
            case 1:
                nm5 nm5Var = (nm5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nm5Var.E0 = fr2.f(floatValue, i4, i3);
                int f = fr2.f(floatValue, i2, i);
                nm5Var.G0 = f;
                nm5Var.W.setColor(f);
                if (nm5Var.V > 0.0f) {
                    nm5Var.invalidate();
                    break;
                }
                break;
            default:
                lib libVar = (lib) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                libVar.r = fr2.f(floatValue2, i4, i3);
                libVar.s = fr2.f(floatValue2, i2, i);
                libVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{libVar.r, libVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                libVar.invalidate();
                break;
        }
    }
}
