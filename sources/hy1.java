// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hy1(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ((iy1) obj).d;
                chatActivityEnterView.K = f2 * floatValue;
                chatActivityEnterView.J2();
                chatActivityEnterView.U0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lv4 lv4Var = ((on3) obj).a;
                lv4Var.d = f2 * floatValue2;
                lv4Var.i = f * floatValue2;
                break;
            case 2:
                x04 x04Var = (x04) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x04Var.O = floatValue3;
                x04Var.N = pm.V1(f2, f, floatValue3);
                x04Var.b.invalidate();
                break;
            case 3:
                la4 la4Var = (la4) obj;
                if (la4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = jp.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    la4Var.d((f * animatedFraction) + f2, animatedFraction);
                    break;
                }
                break;
            case 4:
                ((xz4) obj).w.a(pm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
                bb5 bb5Var = (bb5) obj;
                if (bb5Var.e == 2) {
                    bb5Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    break;
                }
                break;
            case 6:
                ((ex7) obj).g(((Float) valueAnimator.getAnimatedValue()).floatValue(), f2, f);
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                CropAreaView cropAreaView = photoViewer.G1.b.a;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * f2;
                float f3 = photoViewer.c6;
                float f4 = ((photoViewer.g6 - f3) * photoViewer.n6) + f3;
                cropAreaView.r0 = floatValue4;
                cropAreaView.s0 = f4;
                cropAreaView.t0 = 0.0f;
                cropAreaView.u0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.G1.c.b(pm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 8:
                itf itfVar = (itf) obj;
                itfVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + pm.M(28.0f);
                float M2 = f + pm.M(52.0f);
                float f5 = itfVar.H;
                itfVar.K = M - (M * f5);
                itfVar.L = M2 - (f5 * M2);
                itfVar.invalidate();
                break;
            case 9:
                neb nebVar = (neb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nebVar.r.setTranslationY(f2 * floatValue5);
                nebVar.r.b(f * floatValue5);
                break;
            case 10:
                dyf dyfVar = (dyf) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dyfVar.A = (f2 * floatValue6) + dyfVar.p();
                dyfVar.B = (f * floatValue6) + (dyfVar.k.I * 0.14f);
                dyfVar.D = floatValue6 > 0.0f;
                dyfVar.a.invalidate();
                break;
            default:
                c0g c0gVar = (c0g) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c0gVar.R = f2 * floatValue7;
                c0gVar.S = f * floatValue7;
                break;
        }
    }
}
