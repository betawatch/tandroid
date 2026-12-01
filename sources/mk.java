// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                y16 y16Var = (y16) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                y16Var.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y16Var.V0.invalidate();
                y16Var.S0.invalidate();
                y16Var.T0.invalidate();
                while (i < y16Var.V0.getChildCount()) {
                    y16Var.V0.getChildAt(i).setAlpha(((i == y16Var.X0 ? y16Var.Y0 : i == y16Var.W0 ? 1.0f - y16Var.Y0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = q53.f.getInterpolation(y16Var.Y0);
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
                m18 m18Var = (m18) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                m18Var.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m18Var.M0.invalidate();
                m18Var.J0.invalidate();
                m18Var.K0.invalidate();
                while (i < m18Var.M0.getChildCount()) {
                    m18Var.M0.getChildAt(i).setAlpha(((i == m18Var.P0 ? m18Var.Q0 : i == m18Var.O0 ? 1.0f - m18Var.Q0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = q53.f.getInterpolation(m18Var.Q0);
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
                ya8 ya8Var = ((ca8) obj3).a;
                ya8Var.l3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                ya8Var.invalidate();
                if (ya8Var.l3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    ya8Var.g3 = true;
                    try {
                        ya8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                jq8 jq8Var = (jq8) obj3;
                gq8 gq8Var = (gq8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = jq8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gq8Var.setAlpha(floatValue3);
                gq8Var.setScaleX(floatValue3);
                gq8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != jq8Var.e) {
                        childAt.setTranslationY((gq8Var.getMeasuredHeight() * animatedFraction) + (childAt == jq8Var.c ? 0.0f - (gl.M(15.0f) * animatedFraction) : (gl.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                pqb pqbVar = (pqb) obj3;
                pqbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((as1) obj2).getEditField().setAlpha(pqbVar.a);
                ((a77) obj).invalidate();
                break;
            default:
                tyb tybVar = (tyb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                em2 em2Var = (em2) obj;
                tybVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    tybVar.setDrawable(em2Var);
                    break;
                }
                break;
        }
    }
}
