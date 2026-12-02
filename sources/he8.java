// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ he8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.i3.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float S1 = gl.S1(photoViewer.Z5, photoViewer.d6, photoViewer.k6);
                float S12 = gl.S1(photoViewer.W5, photoViewer.b6, photoViewer.k6);
                float S13 = gl.S1(photoViewer.X5, photoViewer.c6, photoViewer.k6);
                cropAreaView.o0 = 0.0f;
                cropAreaView.p0 = S1;
                cropAreaView.q0 = S12;
                cropAreaView.r0 = S13;
                cropAreaView.invalidate();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.M1.v0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.e9;
                photoViewer.M1.setOffsetTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.e9;
                photoViewer.D2();
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.e9;
                photoViewer.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.e9;
                ug8 ug8Var = photoViewer.M1;
                if (ug8Var != null) {
                    ug8Var.T0.invalidate();
                    break;
                }
                break;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.e9;
                photoViewer.M1.v0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                Drawable[] drawableArr9 = PhotoViewer.e9;
                photoViewer.M1.setOffsetTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                Drawable[] drawableArr10 = PhotoViewer.e9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.Y5 = floatValue;
                ug8 ug8Var2 = photoViewer.M1;
                if (ug8Var2 != null && Math.abs(floatValue - ug8Var2.N1) > 0.1f) {
                    ug8Var2.N1 = floatValue;
                    ug8Var2.x0(ug8Var2.y0, ug8Var2.z0, ug8Var2.A0, ug8Var2.D0, ug8Var2.E0);
                }
                photoViewer.f0.invalidate();
                break;
            case 10:
                Drawable[] drawableArr11 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.H0();
                break;
            case 11:
                Drawable[] drawableArr12 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 12:
                Drawable[] drawableArr13 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 13:
                Drawable[] drawableArr14 = PhotoViewer.e9;
                photoViewer.X0[0].e(1, ((Float) valueAnimator.getAnimatedValue()).floatValue(), false);
                break;
            default:
                Drawable[] drawableArr15 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
