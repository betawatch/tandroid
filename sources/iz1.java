// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                chatActivityEnterView.B2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qv4 qv4Var = ((wn3) obj).a;
                qv4Var.d = f2 * floatValue2;
                qv4Var.i = f * floatValue2;
                break;
            case 2:
                a14 a14Var = (a14) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a14Var.L = floatValue3;
                a14Var.K = ol.S1(f2, f, floatValue3);
                a14Var.b.invalidate();
                break;
            case 3:
                ua4 ua4Var = (ua4) obj;
                if (ua4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = ho.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ua4Var.d((f * animatedFraction) + f2, animatedFraction);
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
                photoViewer.D1.c.b(ol.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
                kqc kqcVar = (kqc) obj;
                kqcVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + ol.M(28.0f);
                float M2 = f + ol.M(52.0f);
                float f5 = kqcVar.E;
                kqcVar.H = M - (M * f5);
                kqcVar.I = M2 - (f5 * M2);
                kqcVar.invalidate();
                break;
            case 6:
                ohb ohbVar = (ohb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.r.setTranslationY(f2 * floatValue5);
                ohbVar.r.b(f * floatValue5);
                break;
            case 7:
                dvc dvcVar = (dvc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvcVar.A = (f2 * floatValue6) + dvcVar.g();
                dvcVar.B = (f * floatValue6) + (dvcVar.k.F * 0.14f);
                dvcVar.D = floatValue6 > 0.0f;
                dvcVar.a.invalidate();
                break;
            default:
                fxc fxcVar = (fxc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fxcVar.O = f2 * floatValue7;
                fxcVar.P = f * floatValue7;
                break;
        }
    }
}
