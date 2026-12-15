// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                j56 j56Var = (j56) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                j56Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j56Var.G0.invalidate();
                j56Var.D0.invalidate();
                j56Var.E0.invalidate();
                while (i < j56Var.G0.getChildCount()) {
                    j56Var.G0.getChildAt(i).setAlpha(((i == j56Var.I0 ? j56Var.J0 : i == j56Var.H0 ? 1.0f - j56Var.J0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = f73.f.getInterpolation(j56Var.J0);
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
                r58 r58Var = (r58) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                r58Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r58Var.x0.invalidate();
                r58Var.u0.invalidate();
                r58Var.v0.invalidate();
                while (i < r58Var.x0.getChildCount()) {
                    r58Var.x0.getChildAt(i).setAlpha(((i == r58Var.A0 ? r58Var.B0 : i == r58Var.z0 ? 1.0f - r58Var.B0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = f73.f.getInterpolation(r58Var.B0);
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
                ef8 ef8Var = ((je8) obj3).a;
                ef8Var.W2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                ef8Var.invalidate();
                if (ef8Var.W2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    ef8Var.R2 = true;
                    try {
                        ef8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                mu8 mu8Var = (mu8) obj3;
                ju8 ju8Var = (ju8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = mu8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ju8Var.setAlpha(floatValue3);
                ju8Var.setScaleX(floatValue3);
                ju8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != mu8Var.e) {
                        childAt.setTranslationY((ju8Var.getMeasuredHeight() * animatedFraction) + (childAt == mu8Var.c ? 0.0f - (bm.M(15.0f) * animatedFraction) : (bm.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                ovb ovbVar = (ovb) obj3;
                ovbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ws1) obj2).getEditField().setAlpha(ovbVar.a);
                ((ba7) obj).invalidate();
                break;
            default:
                v3c v3cVar = (v3c) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                nn2 nn2Var = (nn2) obj;
                v3cVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    v3cVar.setDrawable(nn2Var);
                    break;
                }
                break;
        }
    }
}
