// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                yc2 yc2Var = (yc2) obj3;
                ce2 ce2Var = (ce2) obj2;
                vd2 vd2Var = (vd2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = yc2Var.l;
                int i2 = yc2Var.s;
                if (z) {
                    ce2Var.h0 = (-i2) * floatValue2;
                    ce2Var.i0 = (-yc2Var.t) * floatValue2;
                    ce2Var.k0 = (-yc2Var.u) * floatValue2;
                    ce2Var.j0 = (-yc2Var.v) * floatValue2;
                } else {
                    ce2Var.h0 = ((-i2) * floatValue2) - vd2Var.getAnimationOffsetX();
                    ce2Var.i0 = ((-yc2Var.t) * floatValue2) - vd2Var.getAnimationOffsetX();
                    ce2Var.k0 = ((-yc2Var.u) * floatValue2) - vd2Var.getTranslationY();
                    ce2Var.j0 = ((-yc2Var.v) * floatValue2) - vd2Var.getTranslationY();
                }
                vd2Var.invalidate();
                break;
            case 2:
                o46 o46Var = (o46) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                o46Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o46Var.F0.invalidate();
                o46Var.C0.invalidate();
                o46Var.D0.invalidate();
                while (i < o46Var.F0.getChildCount()) {
                    o46Var.F0.getChildAt(i).setAlpha(((i == o46Var.H0 ? o46Var.I0 : i == o46Var.G0 ? 1.0f - o46Var.I0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = t63.f.getInterpolation(o46Var.I0);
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
                y48 y48Var = (y48) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                y48Var.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y48Var.w0.invalidate();
                y48Var.t0.invalidate();
                y48Var.u0.invalidate();
                while (i < y48Var.w0.getChildCount()) {
                    y48Var.w0.getChildAt(i).setAlpha(((i == y48Var.z0 ? y48Var.A0 : i == y48Var.y0 ? 1.0f - y48Var.A0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = t63.f.getInterpolation(y48Var.A0);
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
                ie8 ie8Var = ((nd8) obj3).a;
                ie8Var.V2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                ie8Var.invalidate();
                if (ie8Var.V2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    ie8Var.Q2 = true;
                    try {
                        ie8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                tt8 tt8Var = (tt8) obj3;
                qt8 qt8Var = (qt8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = tt8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qt8Var.setAlpha(floatValue3);
                qt8Var.setScaleX(floatValue3);
                qt8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != tt8Var.e) {
                        childAt.setTranslationY((qt8Var.getMeasuredHeight() * animatedFraction) + (childAt == tt8Var.c ? 0.0f - (bm.M(15.0f) * animatedFraction) : (bm.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                ytb ytbVar = (ytb) obj3;
                ytbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ys1) obj2).getEditField().setAlpha(ytbVar.a);
                ((q97) obj).invalidate();
                break;
            default:
                c2c c2cVar = (c2c) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                bn2 bn2Var = (bn2) obj;
                c2cVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    c2cVar.setDrawable(bn2Var);
                    break;
                }
                break;
        }
    }
}
