// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nz1(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((oz1) obj).d;
                chatActivityEnterView.H = f2 * floatValue;
                chatActivityEnterView.z2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ew4 ew4Var = ((co3) obj).a;
                ew4Var.d = f2 * floatValue2;
                ew4Var.i = f * floatValue2;
                break;
            case 2:
                f14 f14Var = (f14) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f14Var.L = floatValue3;
                f14Var.K = ul.T1(f2, f, floatValue3);
                f14Var.b.invalidate();
                break;
            case 3:
                xa4 xa4Var = (xa4) obj;
                if (xa4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = no.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    xa4Var.d((f * animatedFraction) + f2, animatedFraction);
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
                photoViewer.D1.c.b(ul.T1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
                gsc gscVar = (gsc) obj;
                gscVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + ul.M(28.0f);
                float M2 = f + ul.M(52.0f);
                float f5 = gscVar.E;
                gscVar.H = M - (M * f5);
                gscVar.I = M2 - (f5 * M2);
                gscVar.invalidate();
                break;
            case 6:
                kjb kjbVar = (kjb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kjbVar.r.setTranslationY(f2 * floatValue5);
                kjbVar.r.b(f * floatValue5);
                break;
            case 7:
                axc axcVar = (axc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                axcVar.A = (f2 * floatValue6) + axcVar.g();
                axcVar.B = (f * floatValue6) + (axcVar.k.F * 0.14f);
                axcVar.D = floatValue6 > 0.0f;
                axcVar.a.invalidate();
                break;
            default:
                dzc dzcVar = (dzc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dzcVar.O = f2 * floatValue7;
                dzcVar.P = f * floatValue7;
                break;
        }
    }
}
