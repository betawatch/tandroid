// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m02 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m02(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((n02) obj).d;
                chatActivityEnterView.K = f2 * floatValue;
                chatActivityEnterView.C2();
                chatActivityEnterView.U0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b15 b15Var = ((gr3) obj).a;
                b15Var.d = f2 * floatValue2;
                b15Var.i = f * floatValue2;
                break;
            case 2:
                t44 t44Var = (t44) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t44Var.O = floatValue3;
                t44Var.N = cm.U1(f2, f, floatValue3);
                t44Var.b.invalidate();
                break;
            case 3:
                ef4 ef4Var = (ef4) obj;
                if (ef4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = wo.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ef4Var.d((f * animatedFraction) + f2, animatedFraction);
                    break;
                }
                break;
            case 4:
                ((m55) obj).w.a(cm.U1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
                zg5 zg5Var = (zg5) obj;
                if (zg5Var.e == 2) {
                    zg5Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    break;
                }
                break;
            case 6:
                ((b68) obj).g(((Float) valueAnimator.getAnimatedValue()).floatValue(), f2, f);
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
                photoViewer.G1.c.b(cm.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 8:
                c5d c5dVar = (c5d) obj;
                c5dVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + cm.M(28.0f);
                float M2 = f + cm.M(52.0f);
                float f5 = c5dVar.H;
                c5dVar.K = M - (M * f5);
                c5dVar.L = M2 - (f5 * M2);
                c5dVar.invalidate();
                break;
            case 9:
                qtb qtbVar = (qtb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qtbVar.r.setTranslationY(f2 * floatValue5);
                qtbVar.r.b(f * floatValue5);
                break;
            case 10:
                aad aadVar = (aad) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aadVar.A = (f2 * floatValue6) + aadVar.p();
                aadVar.B = (f * floatValue6) + (aadVar.k.I * 0.14f);
                aadVar.D = floatValue6 > 0.0f;
                aadVar.a.invalidate();
                break;
            default:
                bcd bcdVar = (bcd) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bcdVar.R = f2 * floatValue7;
                bcdVar.S = f * floatValue7;
                break;
        }
    }
}
