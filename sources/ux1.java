// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ux1(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((vx1) obj).d;
                chatActivityEnterView.K = f2 * floatValue;
                chatActivityEnterView.J2();
                chatActivityEnterView.U0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rt4 rt4Var = ((gm3) obj).a;
                rt4Var.d = f2 * floatValue2;
                rt4Var.i = f * floatValue2;
                break;
            case 2:
                hz3 hz3Var = (hz3) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz3Var.O = floatValue3;
                hz3Var.N = pm.V1(f2, f, floatValue3);
                hz3Var.b.invalidate();
                break;
            case 3:
                t84 t84Var = (t84) obj;
                if (t84Var.h) {
                    DecelerateInterpolator decelerateInterpolator = jp.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    t84Var.d((f * animatedFraction) + f2, animatedFraction);
                    break;
                }
                break;
            case 4:
                ((cy4) obj).w.a(pm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
                f95 f95Var = (f95) obj;
                if (f95Var.e == 2) {
                    f95Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    break;
                }
                break;
            case 6:
                ((ou7) obj).g(((Float) valueAnimator.getAnimatedValue()).floatValue(), f2, f);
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
                gtf gtfVar = (gtf) obj;
                gtfVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + pm.M(28.0f);
                float M2 = f + pm.M(52.0f);
                float f5 = gtfVar.H;
                gtfVar.K = M - (M * f5);
                gtfVar.L = M2 - (f5 * M2);
                gtfVar.invalidate();
                break;
            case 9:
                e9b e9bVar = (e9b) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e9bVar.r.setTranslationY(f2 * floatValue5);
                e9bVar.r.b(f * floatValue5);
                break;
            case 10:
                byf byfVar = (byf) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                byfVar.A = (f2 * floatValue6) + byfVar.p();
                byfVar.B = (f * floatValue6) + (byfVar.k.I * 0.14f);
                byfVar.D = floatValue6 > 0.0f;
                byfVar.a.invalidate();
                break;
            default:
                yzf yzfVar = (yzf) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yzfVar.R = f2 * floatValue7;
                yzfVar.S = f * floatValue7;
                break;
        }
    }
}
