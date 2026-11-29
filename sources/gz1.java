// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                chatActivityEnterView.F2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                au4 au4Var = ((gn3) obj).a;
                au4Var.d = f2 * floatValue2;
                au4Var.i = f * floatValue2;
                break;
            case 2:
                c04 c04Var = (c04) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c04Var.L = floatValue3;
                c04Var.K = hm.R1(f2, f, floatValue3);
                c04Var.b.invalidate();
                break;
            case 3:
                w94 w94Var = (w94) obj;
                if (w94Var.h) {
                    DecelerateInterpolator decelerateInterpolator = vo.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    w94Var.d((f * animatedFraction) + f2, animatedFraction);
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
                photoViewer.D1.c.b(hm.R1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
                jnc jncVar = (jnc) obj;
                jncVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float L = f2 + hm.L(28.0f);
                float L2 = f + hm.L(52.0f);
                float f5 = jncVar.E;
                jncVar.H = L - (L * f5);
                jncVar.I = L2 - (f5 * L2);
                jncVar.invalidate();
                break;
            case 6:
                seb sebVar = (seb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sebVar.r.setTranslationY(f2 * floatValue5);
                sebVar.r.b(f * floatValue5);
                break;
            case 7:
                dsc dscVar = (dsc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dscVar.A = (f2 * floatValue6) + dscVar.g();
                dscVar.B = (f * floatValue6) + (dscVar.k.F * 0.14f);
                dscVar.D = floatValue6 > 0.0f;
                dscVar.a.invalidate();
                break;
            default:
                euc eucVar = (euc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eucVar.O = f2 * floatValue7;
                eucVar.P = f * floatValue7;
                break;
        }
    }
}
