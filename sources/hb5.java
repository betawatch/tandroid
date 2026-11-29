// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ View f;

    public /* synthetic */ hb5(View view, int i, int i2, int i3, int i4, byte b) {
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
                ib5 ib5Var = (ib5) view;
                ib5Var.M = co2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                ib5Var.N = co2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ib5Var.G.setColorFilter(new PorterDuffColorFilter(ib5Var.M, PorterDuff.Mode.MULTIPLY));
                ib5Var.F.setColor(ib5Var.M);
                ib5Var.r.setColor(ib5Var.N);
                ib5Var.K.d(co2.p(ib5Var.N, 38));
                ib5Var.invalidate();
                break;
            case 1:
                ec5 ec5Var = (ec5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ec5Var.B0 = co2.f(floatValue, i4, i3);
                int f = co2.f(floatValue, i2, i);
                ec5Var.D0 = f;
                ec5Var.T.setColor(f);
                if (ec5Var.S > 0.0f) {
                    ec5Var.invalidate();
                    break;
                }
                break;
            default:
                v2b v2bVar = (v2b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v2bVar.r = co2.f(floatValue2, i4, i3);
                v2bVar.s = co2.f(floatValue2, i2, i);
                v2bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{v2bVar.r, v2bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                v2bVar.invalidate();
                break;
        }
    }
}
