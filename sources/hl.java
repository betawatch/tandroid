// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                ad2 ad2Var = (ad2) obj3;
                fe2 fe2Var = (fe2) obj2;
                yd2 yd2Var = (yd2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = ad2Var.l;
                int i2 = ad2Var.s;
                if (z) {
                    fe2Var.h0 = (-i2) * floatValue2;
                    fe2Var.i0 = (-ad2Var.t) * floatValue2;
                    fe2Var.k0 = (-ad2Var.u) * floatValue2;
                    fe2Var.j0 = (-ad2Var.v) * floatValue2;
                } else {
                    fe2Var.h0 = ((-i2) * floatValue2) - yd2Var.getAnimationOffsetX();
                    fe2Var.i0 = ((-ad2Var.t) * floatValue2) - yd2Var.getAnimationOffsetX();
                    fe2Var.k0 = ((-ad2Var.u) * floatValue2) - yd2Var.getTranslationY();
                    fe2Var.j0 = ((-ad2Var.v) * floatValue2) - yd2Var.getTranslationY();
                }
                yd2Var.invalidate();
                break;
            case 2:
                y56 y56Var = (y56) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                y56Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y56Var.G0.invalidate();
                y56Var.D0.invalidate();
                y56Var.E0.invalidate();
                while (i < y56Var.G0.getChildCount()) {
                    y56Var.G0.getChildAt(i).setAlpha(((i == y56Var.I0 ? y56Var.J0 : i == y56Var.H0 ? 1.0f - y56Var.J0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = a73.f.getInterpolation(y56Var.J0);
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
                l78 l78Var = (l78) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                l78Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l78Var.x0.invalidate();
                l78Var.u0.invalidate();
                l78Var.v0.invalidate();
                while (i < l78Var.x0.getChildCount()) {
                    l78Var.x0.getChildAt(i).setAlpha(((i == l78Var.A0 ? l78Var.B0 : i == l78Var.z0 ? 1.0f - l78Var.B0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = a73.f.getInterpolation(l78Var.B0);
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
                vg8 vg8Var = ((bg8) obj3).a;
                vg8Var.W2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                vg8Var.invalidate();
                if (vg8Var.W2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    vg8Var.R2 = true;
                    try {
                        vg8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                hw8 hw8Var = (hw8) obj3;
                ew8 ew8Var = (ew8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = hw8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ew8Var.setAlpha(floatValue3);
                ew8Var.setScaleX(floatValue3);
                ew8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != hw8Var.e) {
                        childAt.setTranslationY((ew8Var.getMeasuredHeight() * animatedFraction) + (childAt == hw8Var.c ? 0.0f - (bm.M(15.0f) * animatedFraction) : (bm.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                yxb yxbVar = (yxb) obj3;
                yxbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ps1) obj2).getEditField().setAlpha(yxbVar.a);
                ((gb7) obj).invalidate();
                break;
            default:
                p6c p6cVar = (p6c) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                ln2 ln2Var = (ln2) obj;
                p6cVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    p6cVar.setDrawable(ln2Var);
                    break;
                }
                break;
        }
    }
}
