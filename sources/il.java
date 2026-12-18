// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class il implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ il(Object obj, Object obj2, Object obj3, byte b) {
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
                ee2 ee2Var = (ee2) obj3;
                if2 if2Var = (if2) obj2;
                bf2 bf2Var = (bf2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = ee2Var.l;
                int i2 = ee2Var.s;
                if (z) {
                    if2Var.h0 = (-i2) * floatValue2;
                    if2Var.i0 = (-ee2Var.t) * floatValue2;
                    if2Var.k0 = (-ee2Var.u) * floatValue2;
                    if2Var.j0 = (-ee2Var.v) * floatValue2;
                } else {
                    if2Var.h0 = ((-i2) * floatValue2) - bf2Var.getAnimationOffsetX();
                    if2Var.i0 = ((-ee2Var.t) * floatValue2) - bf2Var.getAnimationOffsetX();
                    if2Var.k0 = ((-ee2Var.u) * floatValue2) - bf2Var.getTranslationY();
                    if2Var.j0 = ((-ee2Var.v) * floatValue2) - bf2Var.getTranslationY();
                }
                bf2Var.invalidate();
                break;
            case 2:
                ra6 ra6Var = (ra6) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                ra6Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ra6Var.J0.invalidate();
                ra6Var.G0.invalidate();
                ra6Var.H0.invalidate();
                while (i < ra6Var.J0.getChildCount()) {
                    ra6Var.J0.getChildAt(i).setAlpha(((i == ra6Var.L0 ? ra6Var.M0 : i == ra6Var.K0 ? 1.0f - ra6Var.M0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = i83.f.getInterpolation(ra6Var.M0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * cm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-cm.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                ic8 ic8Var = (ic8) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                ic8Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ic8Var.A0.invalidate();
                ic8Var.x0.invalidate();
                ic8Var.y0.invalidate();
                while (i < ic8Var.A0.getChildCount()) {
                    ic8Var.A0.getChildAt(i).setAlpha(((i == ic8Var.D0 ? ic8Var.E0 : i == ic8Var.C0 ? 1.0f - ic8Var.E0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = i83.f.getInterpolation(ic8Var.E0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * cm.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-cm.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                xl8 xl8Var = ((dl8) obj3).a;
                xl8Var.Z2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                xl8Var.invalidate();
                if (xl8Var.Z2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    xl8Var.U2 = true;
                    try {
                        xl8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                i19 i19Var = (i19) obj3;
                f19 f19Var = (f19) obj2;
                PremiumPreviewFragment premiumPreviewFragment = i19Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f19Var.setAlpha(floatValue3);
                f19Var.setScaleX(floatValue3);
                f19Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.Y.getChildCount()) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != i19Var.e) {
                        childAt.setTranslationY((f19Var.getMeasuredHeight() * animatedFraction) + (childAt == i19Var.c ? 0.0f - (cm.M(15.0f) * animatedFraction) : (cm.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                t3c t3cVar = (t3c) obj3;
                t3cVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ot1) obj2).getEditField().setAlpha(t3cVar.a);
                ((uf7) obj).invalidate();
                break;
            default:
                hcc hccVar = (hcc) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                qo2 qo2Var = (qo2) obj;
                hccVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    hccVar.setDrawable(qo2Var);
                    break;
                }
                break;
        }
    }
}
