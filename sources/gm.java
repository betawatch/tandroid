// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                xe2 xe2Var = (xe2) obj3;
                dg2 dg2Var = (dg2) obj2;
                wf2 wf2Var = (wf2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = xe2Var.l;
                int i2 = xe2Var.s;
                if (z) {
                    dg2Var.h0 = (-i2) * floatValue2;
                    dg2Var.i0 = (-xe2Var.t) * floatValue2;
                    dg2Var.k0 = (-xe2Var.u) * floatValue2;
                    dg2Var.j0 = (-xe2Var.v) * floatValue2;
                } else {
                    dg2Var.h0 = ((-i2) * floatValue2) - wf2Var.getAnimationOffsetX();
                    dg2Var.i0 = ((-xe2Var.t) * floatValue2) - wf2Var.getAnimationOffsetX();
                    dg2Var.k0 = ((-xe2Var.u) * floatValue2) - wf2Var.getTranslationY();
                    dg2Var.j0 = ((-xe2Var.v) * floatValue2) - wf2Var.getTranslationY();
                }
                wf2Var.invalidate();
                break;
            case 2:
                rb6 rb6Var = (rb6) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                rb6Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rb6Var.J0.invalidate();
                rb6Var.G0.invalidate();
                rb6Var.H0.invalidate();
                while (i < rb6Var.J0.getChildCount()) {
                    rb6Var.J0.getChildAt(i).setAlpha(((i == rb6Var.L0 ? rb6Var.M0 : i == rb6Var.K0 ? 1.0f - rb6Var.M0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = d93.f.getInterpolation(rb6Var.M0);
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
                sd8 sd8Var = (sd8) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                sd8Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd8Var.A0.invalidate();
                sd8Var.x0.invalidate();
                sd8Var.y0.invalidate();
                while (i < sd8Var.A0.getChildCount()) {
                    sd8Var.A0.getChildAt(i).setAlpha(((i == sd8Var.D0 ? sd8Var.E0 : i == sd8Var.C0 ? 1.0f - sd8Var.E0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = d93.f.getInterpolation(sd8Var.E0);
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
                fn8 fn8Var = ((lm8) obj3).a;
                fn8Var.Z2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                fn8Var.invalidate();
                if (fn8Var.Z2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    fn8Var.U2 = true;
                    try {
                        fn8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                r29 r29Var = (r29) obj3;
                o29 o29Var = (o29) obj2;
                PremiumPreviewFragment premiumPreviewFragment = r29Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o29Var.setAlpha(floatValue3);
                o29Var.setScaleX(floatValue3);
                o29Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.Y.getChildCount()) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != r29Var.e) {
                        childAt.setTranslationY((o29Var.getMeasuredHeight() * animatedFraction) + (childAt == r29Var.c ? 0.0f - (an.M(15.0f) * animatedFraction) : (an.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                zod zodVar = (zod) obj3;
                zodVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((eu1) obj2).getEditField().setAlpha(zodVar.a);
                ((xg7) obj).invalidate();
                break;
            default:
                qxd qxdVar = (qxd) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                kp2 kp2Var = (kp2) obj;
                qxdVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    qxdVar.setDrawable(kp2Var);
                    break;
                }
                break;
        }
    }
}
