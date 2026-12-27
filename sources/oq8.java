// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ oq8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.l3.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                CropAreaView cropAreaView = photoViewer.G1.b.a;
                float V1 = an.V1(photoViewer.c6, photoViewer.g6, photoViewer.n6);
                float V12 = an.V1(photoViewer.Z5, photoViewer.e6, photoViewer.n6);
                float V13 = an.V1(photoViewer.a6, photoViewer.f6, photoViewer.n6);
                cropAreaView.r0 = 0.0f;
                cropAreaView.s0 = V1;
                cropAreaView.t0 = V12;
                cropAreaView.u0 = V13;
                cropAreaView.invalidate();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer.P1.q0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.i9;
                photoViewer.P1.setOffsetTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.i9;
                photoViewer.E2();
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.i9;
                photoViewer.o6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.i9;
                bt8 bt8Var = photoViewer.P1;
                if (bt8Var != null) {
                    bt8Var.H0.invalidate();
                    break;
                }
                break;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.i9;
                photoViewer.P1.q0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                Drawable[] drawableArr9 = PhotoViewer.i9;
                photoViewer.P1.setOffsetTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                Drawable[] drawableArr10 = PhotoViewer.i9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.b6 = floatValue;
                bt8 bt8Var2 = photoViewer.P1;
                if (bt8Var2 != null && Math.abs(floatValue - bt8Var2.C1) > 0.1f) {
                    bt8Var2.C1 = floatValue;
                    bt8Var2.s0(bt8Var2.m0, bt8Var2.n0, bt8Var2.o0, bt8Var2.r0, bt8Var2.s0);
                }
                photoViewer.i0.invalidate();
                break;
            case 10:
                Drawable[] drawableArr11 = PhotoViewer.i9;
                photoViewer.o6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.I0();
                break;
            case 11:
                Drawable[] drawableArr12 = PhotoViewer.i9;
                photoViewer.o6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 12:
                Drawable[] drawableArr13 = PhotoViewer.i9;
                photoViewer.o6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 13:
                Drawable[] drawableArr14 = PhotoViewer.i9;
                photoViewer.a1[0].e(1, ((Float) valueAnimator.getAnimatedValue()).floatValue(), false);
                break;
            default:
                Drawable[] drawableArr15 = PhotoViewer.i9;
                photoViewer.o6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
