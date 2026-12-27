// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gm(Object obj, Object obj2, Object obj3, byte b) {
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
                we2 we2Var = (we2) obj3;
                cg2 cg2Var = (cg2) obj2;
                vf2 vf2Var = (vf2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = we2Var.l;
                int i2 = we2Var.s;
                if (z) {
                    cg2Var.h0 = (-i2) * floatValue2;
                    cg2Var.i0 = (-we2Var.t) * floatValue2;
                    cg2Var.k0 = (-we2Var.u) * floatValue2;
                    cg2Var.j0 = (-we2Var.v) * floatValue2;
                } else {
                    cg2Var.h0 = ((-i2) * floatValue2) - vf2Var.getAnimationOffsetX();
                    cg2Var.i0 = ((-we2Var.t) * floatValue2) - vf2Var.getAnimationOffsetX();
                    cg2Var.k0 = ((-we2Var.u) * floatValue2) - vf2Var.getTranslationY();
                    cg2Var.j0 = ((-we2Var.v) * floatValue2) - vf2Var.getTranslationY();
                }
                vf2Var.invalidate();
                break;
            case 2:
                pb6 pb6Var = (pb6) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                pb6Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pb6Var.J0.invalidate();
                pb6Var.G0.invalidate();
                pb6Var.H0.invalidate();
                while (i < pb6Var.J0.getChildCount()) {
                    pb6Var.J0.getChildAt(i).setAlpha(((i == pb6Var.L0 ? pb6Var.M0 : i == pb6Var.K0 ? 1.0f - pb6Var.M0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = c93.f.getInterpolation(pb6Var.M0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * an.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-an.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                sc8 sc8Var = (sc8) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                sc8Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sc8Var.A0.invalidate();
                sc8Var.x0.invalidate();
                sc8Var.y0.invalidate();
                while (i < sc8Var.A0.getChildCount()) {
                    sc8Var.A0.getChildAt(i).setAlpha(((i == sc8Var.D0 ? sc8Var.E0 : i == sc8Var.C0 ? 1.0f - sc8Var.E0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = c93.f.getInterpolation(sc8Var.E0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * an.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-an.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                fm8 fm8Var = ((ll8) obj3).a;
                fm8Var.Z2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                fm8Var.invalidate();
                if (fm8Var.Z2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    fm8Var.U2 = true;
                    try {
                        fm8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                r19 r19Var = (r19) obj3;
                o19 o19Var = (o19) obj2;
                PremiumPreviewFragment premiumPreviewFragment = r19Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o19Var.setAlpha(floatValue3);
                o19Var.setScaleX(floatValue3);
                o19Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.Y.getChildCount()) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != r19Var.e) {
                        childAt.setTranslationY((o19Var.getMeasuredHeight() * animatedFraction) + (childAt == r19Var.c ? 0.0f - (an.M(15.0f) * animatedFraction) : (an.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                qnd qndVar = (qnd) obj3;
                qndVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((du1) obj2).getEditField().setAlpha(qndVar.a);
                ((jg7) obj).invalidate();
                break;
            default:
                ewd ewdVar = (ewd) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                jp2 jp2Var = (jp2) obj;
                ewdVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    ewdVar.setDrawable(jp2Var);
                    break;
                }
                break;
        }
    }
}
