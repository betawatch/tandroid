// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gz1(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((hz1) obj).d;
                chatActivityEnterView.H = f2 * floatValue;
                chatActivityEnterView.A2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ex4 ex4Var = ((so3) obj).a;
                ex4Var.d = f2 * floatValue2;
                ex4Var.i = f * floatValue2;
                break;
            case 2:
                x14 x14Var = (x14) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x14Var.L = floatValue3;
                x14Var.K = bm.V1(f2, f, floatValue3);
                x14Var.b.invalidate();
                break;
            case 3:
                ob4 ob4Var = (ob4) obj;
                if (ob4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = vo.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ob4Var.d((f * animatedFraction) + f2, animatedFraction);
                    break;
                }
                break;
            case 4:
                ((s15) obj).w.a(bm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
                pc5 pc5Var = (pc5) obj;
                if (pc5Var.e == 2) {
                    pc5Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    break;
                }
                break;
            case 6:
                ((e18) obj).g(((Float) valueAnimator.getAnimatedValue()).floatValue(), f2, f);
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * f2;
                float f3 = photoViewer.Z5;
                float f4 = ((photoViewer.d6 - f3) * photoViewer.k6) + f3;
                cropAreaView.o0 = floatValue4;
                cropAreaView.p0 = f4;
                cropAreaView.q0 = 0.0f;
                cropAreaView.r0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.D1.c.b(bm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 8:
                byc bycVar = (byc) obj;
                bycVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + bm.M(28.0f);
                float M2 = f + bm.M(52.0f);
                float f5 = bycVar.E;
                bycVar.H = M - (M * f5);
                bycVar.I = M2 - (f5 * M2);
                bycVar.invalidate();
                break;
            case 9:
                xnb xnbVar = (xnb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xnbVar.r.setTranslationY(f2 * floatValue5);
                xnbVar.r.b(f * floatValue5);
                break;
            case 10:
                x2d x2dVar = (x2d) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x2dVar.A = (f2 * floatValue6) + x2dVar.p();
                x2dVar.B = (f * floatValue6) + (x2dVar.k.F * 0.14f);
                x2dVar.D = floatValue6 > 0.0f;
                x2dVar.a.invalidate();
                break;
            default:
                y4d y4dVar = (y4d) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4dVar.O = f2 * floatValue7;
                y4dVar.P = f * floatValue7;
                break;
        }
    }
}
