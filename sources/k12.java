// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k12 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k12(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((l12) obj).d;
                chatActivityEnterView.K = f2 * floatValue;
                chatActivityEnterView.I2();
                chatActivityEnterView.U0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g25 g25Var = ((ks3) obj).a;
                g25Var.d = f2 * floatValue2;
                g25Var.i = f * floatValue2;
                break;
            case 2:
                a64 a64Var = (a64) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a64Var.O = floatValue3;
                a64Var.N = cn.V1(f2, f, floatValue3);
                a64Var.b.invalidate();
                break;
            case 3:
                ig4 ig4Var = (ig4) obj;
                if (ig4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = wp.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ig4Var.d((f * animatedFraction) + f2, animatedFraction);
                    break;
                }
                break;
            case 4:
                ((t65) obj).w.a(cn.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
                gi5 gi5Var = (gi5) obj;
                if (gi5Var.e == 2) {
                    gi5Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    break;
                }
                break;
            case 6:
                ((q78) obj).g(((Float) valueAnimator.getAnimatedValue()).floatValue(), f2, f);
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                CropAreaView cropAreaView = photoViewer.G1.b.a;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * f2;
                float f3 = photoViewer.c6;
                float f4 = ((photoViewer.g6 - f3) * photoViewer.n6) + f3;
                cropAreaView.r0 = floatValue4;
                cropAreaView.s0 = f4;
                cropAreaView.t0 = 0.0f;
                cropAreaView.u0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.G1.c.b(cn.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 8:
                l7d l7dVar = (l7d) obj;
                l7dVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + cn.M(28.0f);
                float M2 = f + cn.M(52.0f);
                float f5 = l7dVar.H;
                l7dVar.K = M - (M * f5);
                l7dVar.L = M2 - (f5 * M2);
                l7dVar.invalidate();
                break;
            case 9:
                svb svbVar = (svb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                svbVar.r.setTranslationY(f2 * floatValue5);
                svbVar.r.b(f * floatValue5);
                break;
            case 10:
                mcd mcdVar = (mcd) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mcdVar.A = (f2 * floatValue6) + mcdVar.p();
                mcdVar.B = (f * floatValue6) + (mcdVar.k.I * 0.14f);
                mcdVar.D = floatValue6 > 0.0f;
                mcdVar.a.invalidate();
                break;
            default:
                oed oedVar = (oed) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oedVar.R = f2 * floatValue7;
                oedVar.S = f * floatValue7;
                break;
        }
    }
}
