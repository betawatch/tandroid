// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nk(Object obj, Object obj2, Object obj3, byte b) {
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
                ib2 ib2Var = (ib2) obj3;
                mc2 mc2Var = (mc2) obj2;
                fc2 fc2Var = (fc2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = ib2Var.l;
                int i2 = ib2Var.s;
                if (z) {
                    mc2Var.h0 = (-i2) * floatValue2;
                    mc2Var.i0 = (-ib2Var.t) * floatValue2;
                    mc2Var.k0 = (-ib2Var.u) * floatValue2;
                    mc2Var.j0 = (-ib2Var.v) * floatValue2;
                } else {
                    mc2Var.h0 = ((-i2) * floatValue2) - fc2Var.getAnimationOffsetX();
                    mc2Var.i0 = ((-ib2Var.t) * floatValue2) - fc2Var.getAnimationOffsetX();
                    mc2Var.k0 = ((-ib2Var.u) * floatValue2) - fc2Var.getTranslationY();
                    mc2Var.j0 = ((-ib2Var.v) * floatValue2) - fc2Var.getTranslationY();
                }
                fc2Var.invalidate();
                break;
            case 2:
                b16 b16Var = (b16) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                b16Var.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b16Var.V0.invalidate();
                b16Var.S0.invalidate();
                b16Var.T0.invalidate();
                while (i < b16Var.V0.getChildCount()) {
                    b16Var.V0.getChildAt(i).setAlpha(((i == b16Var.X0 ? b16Var.Y0 : i == b16Var.W0 ? 1.0f - b16Var.Y0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = v43.f.getInterpolation(b16Var.Y0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * hl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-hl.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                h08 h08Var = (h08) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                h08Var.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h08Var.M0.invalidate();
                h08Var.J0.invalidate();
                h08Var.K0.invalidate();
                while (i < h08Var.M0.getChildCount()) {
                    h08Var.M0.getChildAt(i).setAlpha(((i == h08Var.P0 ? h08Var.Q0 : i == h08Var.O0 ? 1.0f - h08Var.Q0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = v43.f.getInterpolation(h08Var.Q0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * hl.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-hl.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                t98 t98Var = ((y88) obj3).a;
                t98Var.l3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                t98Var.invalidate();
                if (t98Var.l3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    t98Var.g3 = true;
                    try {
                        t98Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                ep8 ep8Var = (ep8) obj3;
                bp8 bp8Var = (bp8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = ep8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bp8Var.setAlpha(floatValue3);
                bp8Var.setScaleX(floatValue3);
                bp8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != ep8Var.e) {
                        childAt.setTranslationY((bp8Var.getMeasuredHeight() * animatedFraction) + (childAt == ep8Var.c ? 0.0f - (hl.M(15.0f) * animatedFraction) : (hl.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                hpb hpbVar = (hpb) obj3;
                hpbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((pr1) obj2).getEditField().setAlpha(hpbVar.a);
                ((r12) obj).invalidate();
                break;
            default:
                lxb lxbVar = (lxb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                ll2 ll2Var = (ll2) obj;
                lxbVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    lxbVar.setDrawable(ll2Var);
                    break;
                }
                break;
        }
    }
}
