// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class id implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ id(os8 os8Var, ls8 ls8Var, ValueAnimator valueAnimator) {
        this.a = (byte) 6;
        this.b = os8Var;
        this.d = ls8Var;
        this.c = valueAnimator;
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
                Window window = (Window) obj;
                if (((wd) obj3).k1 == ((ValueAnimator) obj2)) {
                    window.setDimAmount(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            case 1:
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
            case 2:
                tc2 tc2Var = (tc2) obj3;
                xd2 xd2Var = (xd2) obj2;
                qd2 qd2Var = (qd2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = tc2Var.l;
                int i2 = tc2Var.s;
                if (z) {
                    xd2Var.h0 = (-i2) * floatValue2;
                    xd2Var.i0 = (-tc2Var.t) * floatValue2;
                    xd2Var.k0 = (-tc2Var.u) * floatValue2;
                    xd2Var.j0 = (-tc2Var.v) * floatValue2;
                } else {
                    xd2Var.h0 = ((-i2) * floatValue2) - qd2Var.getAnimationOffsetX();
                    xd2Var.i0 = ((-tc2Var.t) * floatValue2) - qd2Var.getAnimationOffsetX();
                    xd2Var.k0 = ((-tc2Var.u) * floatValue2) - qd2Var.getTranslationY();
                    xd2Var.j0 = ((-tc2Var.v) * floatValue2) - qd2Var.getTranslationY();
                }
                qd2Var.invalidate();
                break;
            case 3:
                i36 i36Var = (i36) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                i36Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i36Var.F0.invalidate();
                i36Var.C0.invalidate();
                i36Var.D0.invalidate();
                while (i < i36Var.F0.getChildCount()) {
                    i36Var.F0.getChildAt(i).setAlpha(((i == i36Var.H0 ? i36Var.I0 : i == i36Var.G0 ? 1.0f - i36Var.I0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = n63.f.getInterpolation(i36Var.I0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * ul.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-ul.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                q38 q38Var = (q38) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                q38Var.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q38Var.w0.invalidate();
                q38Var.t0.invalidate();
                q38Var.u0.invalidate();
                while (i < q38Var.w0.getChildCount()) {
                    q38Var.w0.getChildAt(i).setAlpha(((i == q38Var.z0 ? q38Var.A0 : i == q38Var.y0 ? 1.0f - q38Var.A0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = n63.f.getInterpolation(q38Var.A0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * ul.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-ul.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                dd8 dd8Var = ((jc8) obj3).a;
                dd8Var.V2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                dd8Var.invalidate();
                if (dd8Var.V2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    dd8Var.Q2 = true;
                    try {
                        dd8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 6:
                os8 os8Var = (os8) obj3;
                ls8 ls8Var = (ls8) obj;
                PremiumPreviewFragment premiumPreviewFragment = os8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ls8Var.setAlpha(floatValue3);
                ls8Var.setScaleX(floatValue3);
                ls8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj2).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != os8Var.e) {
                        childAt.setTranslationY((ls8Var.getMeasuredHeight() * animatedFraction) + (childAt == os8Var.c ? 0.0f - (ul.M(15.0f) * animatedFraction) : (ul.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 7:
                ctb ctbVar = (ctb) obj3;
                ctbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ts1) obj2).getEditField().setAlpha(ctbVar.a);
                ((l87) obj).invalidate();
                break;
            default:
                i1c i1cVar = (i1c) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                wm2 wm2Var = (wm2) obj;
                i1cVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    i1cVar.setDrawable(wm2Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ id(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
