// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hl(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ImageView imageView = (ImageView) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                Drawable drawable = (Drawable) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float abs = Math.abs(floatValue - 0.5f) + 0.5f;
                imageView.setScaleX(abs);
                imageView.setScaleY(abs);
                if (floatValue >= 0.5f && !atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    imageView.setImageDrawable(drawable);
                    break;
                }
                break;
            case 1:
                bd2 bd2Var = (bd2) obj3;
                fe2 fe2Var = (fe2) obj2;
                yd2 yd2Var = (yd2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = bd2Var.l;
                int i2 = bd2Var.s;
                if (z) {
                    fe2Var.h0 = (-i2) * floatValue2;
                    fe2Var.i0 = (-bd2Var.t) * floatValue2;
                    fe2Var.k0 = (-bd2Var.u) * floatValue2;
                    fe2Var.j0 = (-bd2Var.v) * floatValue2;
                } else {
                    fe2Var.h0 = ((-i2) * floatValue2) - yd2Var.getAnimationOffsetX();
                    fe2Var.i0 = ((-bd2Var.t) * floatValue2) - yd2Var.getAnimationOffsetX();
                    fe2Var.k0 = ((-bd2Var.u) * floatValue2) - yd2Var.getTranslationY();
                    fe2Var.j0 = ((-bd2Var.v) * floatValue2) - yd2Var.getTranslationY();
                }
                yd2Var.invalidate();
                break;
            case 2:
                k56 k56Var = (k56) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                k56Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k56Var.G0.invalidate();
                k56Var.D0.invalidate();
                k56Var.E0.invalidate();
                while (i < k56Var.G0.getChildCount()) {
                    k56Var.G0.getChildAt(i).setAlpha(((i == k56Var.I0 ? k56Var.J0 : i == k56Var.H0 ? 1.0f - k56Var.J0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = f73.f.getInterpolation(k56Var.J0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-bm.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                s58 s58Var = (s58) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                s58Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s58Var.x0.invalidate();
                s58Var.u0.invalidate();
                s58Var.v0.invalidate();
                while (i < s58Var.x0.getChildCount()) {
                    s58Var.x0.getChildAt(i).setAlpha(((i == s58Var.A0 ? s58Var.B0 : i == s58Var.z0 ? 1.0f - s58Var.B0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = f73.f.getInterpolation(s58Var.B0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-bm.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                ff8 ff8Var = ((ke8) obj3).a;
                ff8Var.W2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                ff8Var.invalidate();
                if (ff8Var.W2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    ff8Var.R2 = true;
                    try {
                        ff8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                nu8 nu8Var = (nu8) obj3;
                ku8 ku8Var = (ku8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = nu8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ku8Var.setAlpha(floatValue3);
                ku8Var.setScaleX(floatValue3);
                ku8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != nu8Var.e) {
                        childAt.setTranslationY((ku8Var.getMeasuredHeight() * animatedFraction) + (childAt == nu8Var.c ? 0.0f - (bm.M(15.0f) * animatedFraction) : (bm.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                qvb qvbVar = (qvb) obj3;
                qvbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ws1) obj2).getEditField().setAlpha(qvbVar.a);
                ((ca7) obj).invalidate();
                break;
            default:
                x3c x3cVar = (x3c) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                nn2 nn2Var = (nn2) obj;
                x3cVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    x3cVar.setDrawable(nn2Var);
                    break;
                }
                break;
        }
    }
}
