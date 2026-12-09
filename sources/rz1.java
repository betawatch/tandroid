// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rz1(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((sz1) obj).d;
                chatActivityEnterView.H = f2 * floatValue;
                chatActivityEnterView.z2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw4 jw4Var = ((fo3) obj).a;
                jw4Var.d = f2 * floatValue2;
                jw4Var.i = f * floatValue2;
                break;
            case 2:
                k14 k14Var = (k14) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k14Var.L = floatValue3;
                k14Var.K = bm.U1(f2, f, floatValue3);
                k14Var.b.invalidate();
                break;
            case 3:
                bb4 bb4Var = (bb4) obj;
                if (bb4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = uo.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    bb4Var.d((f * animatedFraction) + f2, animatedFraction);
                    break;
                }
                break;
            case 4:
                ((q05) obj).w.a(bm.U1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 5:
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
                photoViewer.D1.c.b(bm.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 6:
                ysc yscVar = (ysc) obj;
                yscVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + bm.M(28.0f);
                float M2 = f + bm.M(52.0f);
                float f5 = yscVar.E;
                yscVar.H = M - (M * f5);
                yscVar.I = M2 - (f5 * M2);
                yscVar.invalidate();
                break;
            case 7:
                gkb gkbVar = (gkb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gkbVar.r.setTranslationY(f2 * floatValue5);
                gkbVar.r.b(f * floatValue5);
                break;
            case 8:
                txc txcVar = (txc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                txcVar.A = (f2 * floatValue6) + txcVar.g();
                txcVar.B = (f * floatValue6) + (txcVar.k.F * 0.14f);
                txcVar.D = floatValue6 > 0.0f;
                txcVar.a.invalidate();
                break;
            default:
                vzc vzcVar = (vzc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vzcVar.O = f2 * floatValue7;
                vzcVar.P = f * floatValue7;
                break;
        }
    }
}
