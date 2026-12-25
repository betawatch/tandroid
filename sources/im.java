// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class im implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ im(Object obj, Object obj2, Object obj3, byte b) {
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
                ef2 ef2Var = (ef2) obj3;
                kg2 kg2Var = (kg2) obj2;
                dg2 dg2Var = (dg2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = ef2Var.l;
                int i2 = ef2Var.s;
                if (z) {
                    kg2Var.h0 = (-i2) * floatValue2;
                    kg2Var.i0 = (-ef2Var.t) * floatValue2;
                    kg2Var.k0 = (-ef2Var.u) * floatValue2;
                    kg2Var.j0 = (-ef2Var.v) * floatValue2;
                } else {
                    kg2Var.h0 = ((-i2) * floatValue2) - dg2Var.getAnimationOffsetX();
                    kg2Var.i0 = ((-ef2Var.t) * floatValue2) - dg2Var.getAnimationOffsetX();
                    kg2Var.k0 = ((-ef2Var.u) * floatValue2) - dg2Var.getTranslationY();
                    kg2Var.j0 = ((-ef2Var.v) * floatValue2) - dg2Var.getTranslationY();
                }
                dg2Var.invalidate();
                break;
            case 2:
                wb6 wb6Var = (wb6) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                wb6Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wb6Var.J0.invalidate();
                wb6Var.G0.invalidate();
                wb6Var.H0.invalidate();
                while (i < wb6Var.J0.getChildCount()) {
                    wb6Var.J0.getChildAt(i).setAlpha(((i == wb6Var.L0 ? wb6Var.M0 : i == wb6Var.K0 ? 1.0f - wb6Var.M0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = k93.f.getInterpolation(wb6Var.M0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * cn.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-cn.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                xc8 xc8Var = (xc8) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                xc8Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc8Var.A0.invalidate();
                xc8Var.x0.invalidate();
                xc8Var.y0.invalidate();
                while (i < xc8Var.A0.getChildCount()) {
                    xc8Var.A0.getChildAt(i).setAlpha(((i == xc8Var.D0 ? xc8Var.E0 : i == xc8Var.C0 ? 1.0f - xc8Var.E0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = k93.f.getInterpolation(xc8Var.E0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * cn.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-cn.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                jm8 jm8Var = ((pl8) obj3).a;
                jm8Var.Z2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                jm8Var.invalidate();
                if (jm8Var.Z2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    jm8Var.U2 = true;
                    try {
                        jm8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                v19 v19Var = (v19) obj3;
                s19 s19Var = (s19) obj2;
                PremiumPreviewFragment premiumPreviewFragment = v19Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s19Var.setAlpha(floatValue3);
                s19Var.setScaleX(floatValue3);
                s19Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.Y.getChildCount()) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != v19Var.e) {
                        childAt.setTranslationY((s19Var.getMeasuredHeight() * animatedFraction) + (childAt == v19Var.c ? 0.0f - (cn.M(15.0f) * animatedFraction) : (cn.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                o4c o4cVar = (o4c) obj3;
                o4cVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ju1) obj2).getEditField().setAlpha(o4cVar.a);
                ((sg7) obj).invalidate();
                break;
            default:
                ddc ddcVar = (ddc) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                qp2 qp2Var = (qp2) obj;
                ddcVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    ddcVar.setDrawable(qp2Var);
                    break;
                }
                break;
        }
    }
}
