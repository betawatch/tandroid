// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ View f;

    public /* synthetic */ bg5(View view, int i, int i2, int i3, int i4, byte b) {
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
                cg5 cg5Var = (cg5) view;
                cg5Var.M = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                cg5Var.N = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                cg5Var.G.setColorFilter(new PorterDuffColorFilter(cg5Var.M, PorterDuff.Mode.MULTIPLY));
                cg5Var.F.setColor(cg5Var.M);
                cg5Var.r.setColor(cg5Var.N);
                cg5Var.K.d(hp2.o(cg5Var.N, 38));
                cg5Var.invalidate();
                break;
            case 1:
                yg5 yg5Var = (yg5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yg5Var.B0 = hp2.f(floatValue, i4, i3);
                int f = hp2.f(floatValue, i2, i);
                yg5Var.D0 = f;
                yg5Var.T.setColor(f);
                if (yg5Var.S > 0.0f) {
                    yg5Var.invalidate();
                    break;
                }
                break;
            default:
                aab aabVar = (aab) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aabVar.r = hp2.f(floatValue2, i4, i3);
                aabVar.s = hp2.f(floatValue2, i2, i);
                aabVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{aabVar.r, aabVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                aabVar.invalidate();
                break;
        }
    }
}
