// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ View f;

    public /* synthetic */ pb5(View view, int i, int i2, int i3, int i4, byte b) {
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
                qb5 qb5Var = (qb5) view;
                qb5Var.M = fn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                qb5Var.N = fn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                qb5Var.G.setColorFilter(new PorterDuffColorFilter(qb5Var.M, PorterDuff.Mode.MULTIPLY));
                qb5Var.F.setColor(qb5Var.M);
                qb5Var.r.setColor(qb5Var.N);
                qb5Var.K.d(fn2.o(qb5Var.N, 38));
                qb5Var.invalidate();
                break;
            case 1:
                mc5 mc5Var = (mc5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mc5Var.B0 = fn2.f(floatValue, i4, i3);
                int f = fn2.f(floatValue, i2, i);
                mc5Var.D0 = f;
                mc5Var.T.setColor(f);
                if (mc5Var.S > 0.0f) {
                    mc5Var.invalidate();
                    break;
                }
                break;
            default:
                v3b v3bVar = (v3b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v3bVar.r = fn2.f(floatValue2, i4, i3);
                v3bVar.s = fn2.f(floatValue2, i2, i);
                v3bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{v3bVar.r, v3bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                v3bVar.invalidate();
                break;
        }
    }
}
