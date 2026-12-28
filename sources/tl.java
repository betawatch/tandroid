// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tl(Object obj, Object obj2, Object obj3, byte b) {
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
                pc2 pc2Var = (pc2) obj3;
                vd2 vd2Var = (vd2) obj2;
                od2 od2Var = (od2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = pc2Var.l;
                int i2 = pc2Var.s;
                if (z) {
                    vd2Var.h0 = (-i2) * floatValue2;
                    vd2Var.i0 = (-pc2Var.t) * floatValue2;
                    vd2Var.k0 = (-pc2Var.u) * floatValue2;
                    vd2Var.j0 = (-pc2Var.v) * floatValue2;
                } else {
                    vd2Var.h0 = ((-i2) * floatValue2) - od2Var.getAnimationOffsetX();
                    vd2Var.i0 = ((-pc2Var.t) * floatValue2) - od2Var.getAnimationOffsetX();
                    vd2Var.k0 = ((-pc2Var.u) * floatValue2) - od2Var.getTranslationY();
                    vd2Var.j0 = ((-pc2Var.v) * floatValue2) - od2Var.getTranslationY();
                }
                od2Var.invalidate();
                break;
            case 2:
                t56 t56Var = (t56) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                t56Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t56Var.J0.invalidate();
                t56Var.G0.invalidate();
                t56Var.H0.invalidate();
                while (i < t56Var.J0.getChildCount()) {
                    t56Var.J0.getChildAt(i).setAlpha(((i == t56Var.L0 ? t56Var.M0 : i == t56Var.K0 ? 1.0f - t56Var.M0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = h63.f.getInterpolation(t56Var.M0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * nm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-nm.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                y58 y58Var = (y58) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                y58Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y58Var.A0.invalidate();
                y58Var.x0.invalidate();
                y58Var.y0.invalidate();
                while (i < y58Var.A0.getChildCount()) {
                    y58Var.A0.getChildAt(i).setAlpha(((i == y58Var.D0 ? y58Var.E0 : i == y58Var.C0 ? 1.0f - y58Var.E0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = h63.f.getInterpolation(y58Var.E0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * nm.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-nm.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                bf8 bf8Var = ((he8) obj3).a;
                bf8Var.Z2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                bf8Var.invalidate();
                if (bf8Var.Z2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    bf8Var.U2 = true;
                    try {
                        bf8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                fu8 fu8Var = (fu8) obj3;
                du8 du8Var = (du8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = fu8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                du8Var.setAlpha(floatValue3);
                du8Var.setScaleX(floatValue3);
                du8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.Y.getChildCount()) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != fu8Var.e) {
                        childAt.setTranslationY((du8Var.getMeasuredHeight() * animatedFraction) + (childAt == fu8Var.c ? 0.0f - (nm.M(15.0f) * animatedFraction) : (nm.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                lge lgeVar = (lge) obj3;
                lgeVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((rs1) obj2).getEditField().setAlpha(lgeVar.a);
                ((z97) obj).invalidate();
                break;
            default:
                roe roeVar = (roe) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                vm2 vm2Var = (vm2) obj;
                roeVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    roeVar.setDrawable(vm2Var);
                    break;
                }
                break;
        }
    }
}
