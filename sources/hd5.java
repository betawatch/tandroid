// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ View f;

    public /* synthetic */ hd5(View view, int i, int i2, int i3, int i4, byte b) {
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
                id5 id5Var = (id5) view;
                id5Var.M = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                id5Var.N = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                id5Var.G.setColorFilter(new PorterDuffColorFilter(id5Var.M, PorterDuff.Mode.MULTIPLY));
                id5Var.F.setColor(id5Var.M);
                id5Var.r.setColor(id5Var.N);
                id5Var.K.d(lo2.o(id5Var.N, 38));
                id5Var.invalidate();
                break;
            case 1:
                ee5 ee5Var = (ee5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ee5Var.B0 = lo2.f(floatValue, i4, i3);
                int f = lo2.f(floatValue, i2, i);
                ee5Var.D0 = f;
                ee5Var.T.setColor(f);
                if (ee5Var.S > 0.0f) {
                    ee5Var.invalidate();
                    break;
                }
                break;
            default:
                s5b s5bVar = (s5b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s5bVar.r = lo2.f(floatValue2, i4, i3);
                s5bVar.s = lo2.f(floatValue2, i2, i);
                s5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{s5bVar.r, s5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                s5bVar.invalidate();
                break;
        }
    }
}
