// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mk(Object obj, Object obj2, Object obj3, byte b) {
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
                bc2 bc2Var = (bc2) obj3;
                fd2 fd2Var = (fd2) obj2;
                yc2 yc2Var = (yc2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = bc2Var.l;
                int i2 = bc2Var.s;
                if (z) {
                    fd2Var.h0 = (-i2) * floatValue2;
                    fd2Var.i0 = (-bc2Var.t) * floatValue2;
                    fd2Var.k0 = (-bc2Var.u) * floatValue2;
                    fd2Var.j0 = (-bc2Var.v) * floatValue2;
                } else {
                    fd2Var.h0 = ((-i2) * floatValue2) - yc2Var.getAnimationOffsetX();
                    fd2Var.i0 = ((-bc2Var.t) * floatValue2) - yc2Var.getAnimationOffsetX();
                    fd2Var.k0 = ((-bc2Var.u) * floatValue2) - yc2Var.getTranslationY();
                    fd2Var.j0 = ((-bc2Var.v) * floatValue2) - yc2Var.getTranslationY();
                }
                yc2Var.invalidate();
                break;
            case 2:
                z16 z16Var = (z16) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                z16Var.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z16Var.V0.invalidate();
                z16Var.S0.invalidate();
                z16Var.T0.invalidate();
                while (i < z16Var.V0.getChildCount()) {
                    z16Var.V0.getChildAt(i).setAlpha(((i == z16Var.X0 ? z16Var.Y0 : i == z16Var.W0 ? 1.0f - z16Var.Y0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = q53.f.getInterpolation(z16Var.Y0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * gl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-gl.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                l18 l18Var = (l18) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                l18Var.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l18Var.M0.invalidate();
                l18Var.J0.invalidate();
                l18Var.K0.invalidate();
                while (i < l18Var.M0.getChildCount()) {
                    l18Var.M0.getChildAt(i).setAlpha(((i == l18Var.P0 ? l18Var.Q0 : i == l18Var.O0 ? 1.0f - l18Var.Q0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = q53.f.getInterpolation(l18Var.Q0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * gl.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-gl.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                xa8 xa8Var = ((ba8) obj3).a;
                xa8Var.l3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                xa8Var.invalidate();
                if (xa8Var.l3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    xa8Var.g3 = true;
                    try {
                        xa8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                iq8 iq8Var = (iq8) obj3;
                fq8 fq8Var = (fq8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = iq8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq8Var.setAlpha(floatValue3);
                fq8Var.setScaleX(floatValue3);
                fq8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != iq8Var.e) {
                        childAt.setTranslationY((fq8Var.getMeasuredHeight() * animatedFraction) + (childAt == iq8Var.c ? 0.0f - (gl.M(15.0f) * animatedFraction) : (gl.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                nqb nqbVar = (nqb) obj3;
                nqbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((as1) obj2).getEditField().setAlpha(nqbVar.a);
                ((b77) obj).invalidate();
                break;
            default:
                ryb rybVar = (ryb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                em2 em2Var = (em2) obj;
                rybVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    rybVar.setDrawable(em2Var);
                    break;
                }
                break;
        }
    }
}
