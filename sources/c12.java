// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c12 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c12(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((d12) obj).d;
                chatActivityEnterView.K = f2 * floatValue;
                chatActivityEnterView.I2();
                chatActivityEnterView.U0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z15 z15Var = ((ds3) obj).a;
                z15Var.d = f2 * floatValue2;
                z15Var.i = f * floatValue2;
                break;
            case 2:
                t54 t54Var = (t54) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t54Var.O = floatValue3;
                t54Var.N = an.V1(f2, f, floatValue3);
                t54Var.b.invalidate();
                break;
            case 3:
                ag4 ag4Var = (ag4) obj;
                if (ag4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = up.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ag4Var.d((f * animatedFraction) + f2, animatedFraction);
                    break;
                }
                break;
            case 4:
                ((m65) obj).w.a(an.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
                vh5 vh5Var = (vh5) obj;
                if (vh5Var.e == 2) {
                    vh5Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    break;
                }
                break;
            case 6:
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
                photoViewer.G1.c.b(an.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 7:
                dpe dpeVar = (dpe) obj;
                dpeVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + an.M(28.0f);
                float M2 = f + an.M(52.0f);
                float f5 = dpeVar.H;
                dpeVar.K = M - (M * f5);
                dpeVar.L = M2 - (f5 * M2);
                dpeVar.invalidate();
                break;
            case 8:
                nub nubVar = (nub) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nubVar.r.setTranslationY(f2 * floatValue5);
                nubVar.r.b(f * floatValue5);
                break;
            case 9:
                fue fueVar = (fue) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fueVar.A = (f2 * floatValue6) + fueVar.p();
                fueVar.B = (f * floatValue6) + (fueVar.k.I * 0.14f);
                fueVar.D = floatValue6 > 0.0f;
                fueVar.a.invalidate();
                break;
            default:
                hwe hweVar = (hwe) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hweVar.R = f2 * floatValue7;
                hweVar.S = f * floatValue7;
                break;
        }
    }
}
