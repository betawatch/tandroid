// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uk(Object obj, Object obj2, Object obj3, byte b) {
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
                oc2 oc2Var = (oc2) obj3;
                sd2 sd2Var = (sd2) obj2;
                ld2 ld2Var = (ld2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = oc2Var.l;
                int i2 = oc2Var.s;
                if (z) {
                    sd2Var.h0 = (-i2) * floatValue2;
                    sd2Var.i0 = (-oc2Var.t) * floatValue2;
                    sd2Var.k0 = (-oc2Var.u) * floatValue2;
                    sd2Var.j0 = (-oc2Var.v) * floatValue2;
                } else {
                    sd2Var.h0 = ((-i2) * floatValue2) - ld2Var.getAnimationOffsetX();
                    sd2Var.i0 = ((-oc2Var.t) * floatValue2) - ld2Var.getAnimationOffsetX();
                    sd2Var.k0 = ((-oc2Var.u) * floatValue2) - ld2Var.getTranslationY();
                    sd2Var.j0 = ((-oc2Var.v) * floatValue2) - ld2Var.getTranslationY();
                }
                ld2Var.invalidate();
                break;
            case 2:
                s26 s26Var = (s26) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                s26Var.c1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s26Var.Z0.invalidate();
                s26Var.W0.invalidate();
                s26Var.X0.invalidate();
                while (i < s26Var.Z0.getChildCount()) {
                    s26Var.Z0.getChildAt(i).setAlpha(((i == s26Var.b1 ? s26Var.c1 : i == s26Var.a1 ? 1.0f - s26Var.c1 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = j63.f.getInterpolation(s26Var.c1);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * ol.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-ol.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                b28 b28Var = (b28) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                b28Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b28Var.Q0.invalidate();
                b28Var.N0.invalidate();
                b28Var.O0.invalidate();
                while (i < b28Var.Q0.getChildCount()) {
                    b28Var.Q0.getChildAt(i).setAlpha(((i == b28Var.T0 ? b28Var.U0 : i == b28Var.S0 ? 1.0f - b28Var.U0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = j63.f.getInterpolation(b28Var.U0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * ol.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-ol.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                nb8 nb8Var = ((ra8) obj3).a;
                nb8Var.p3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                nb8Var.invalidate();
                if (nb8Var.p3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    nb8Var.k3 = true;
                    try {
                        nb8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                xq8 xq8Var = (xq8) obj3;
                uq8 uq8Var = (uq8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = xq8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uq8Var.setAlpha(floatValue3);
                uq8Var.setScaleX(floatValue3);
                uq8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != xq8Var.e) {
                        childAt.setTranslationY((uq8Var.getMeasuredHeight() * animatedFraction) + (childAt == xq8Var.c ? 0.0f - (ol.M(15.0f) * animatedFraction) : (ol.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                hrb hrbVar = (hrb) obj3;
                hrbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ns1) obj2).getEditField().setAlpha(hrbVar.a);
                ((t77) obj).invalidate();
                break;
            default:
                lzb lzbVar = (lzb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                sm2 sm2Var = (sm2) obj;
                lzbVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    lzbVar.setDrawable(sm2Var);
                    break;
                }
                break;
        }
    }
}
