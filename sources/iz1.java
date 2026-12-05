// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ iz1(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((jz1) obj).d;
                chatActivityEnterView.H = f2 * floatValue;
                chatActivityEnterView.z2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv4 zv4Var = ((wn3) obj).a;
                zv4Var.d = f2 * floatValue2;
                zv4Var.i = f * floatValue2;
                break;
            case 2:
                b14 b14Var = (b14) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b14Var.L = floatValue3;
                b14Var.K = pl.T1(f2, f, floatValue3);
                b14Var.b.invalidate();
                break;
            case 3:
                ta4 ta4Var = (ta4) obj;
                if (ta4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = io.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ta4Var.d((f * animatedFraction) + f2, animatedFraction);
                    break;
                }
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * f2;
                float f3 = photoViewer.Z5;
                float f4 = ((photoViewer.d6 - f3) * photoViewer.k6) + f3;
                cropAreaView.o0 = floatValue4;
                cropAreaView.p0 = f4;
                cropAreaView.q0 = 0.0f;
                cropAreaView.r0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.D1.c.b(pl.T1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
                yrc yrcVar = (yrc) obj;
                yrcVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + pl.M(28.0f);
                float M2 = f + pl.M(52.0f);
                float f5 = yrcVar.E;
                yrcVar.H = M - (M * f5);
                yrcVar.I = M2 - (f5 * M2);
                yrcVar.invalidate();
                break;
            case 6:
                bjb bjbVar = (bjb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bjbVar.r.setTranslationY(f2 * floatValue5);
                bjbVar.r.b(f * floatValue5);
                break;
            case 7:
                twc twcVar = (twc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twcVar.A = (f2 * floatValue6) + twcVar.g();
                twcVar.B = (f * floatValue6) + (twcVar.k.F * 0.14f);
                twcVar.D = floatValue6 > 0.0f;
                twcVar.a.invalidate();
                break;
            default:
                wyc wycVar = (wyc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wycVar.O = f2 * floatValue7;
                wycVar.P = f * floatValue7;
                break;
        }
    }
}
