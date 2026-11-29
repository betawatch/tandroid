// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nl(Object obj, Object obj2, Object obj3, byte b) {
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
                ec2 ec2Var = (ec2) obj3;
                id2 id2Var = (id2) obj2;
                bd2 bd2Var = (bd2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = ec2Var.l;
                int i2 = ec2Var.s;
                if (z) {
                    id2Var.h0 = (-i2) * floatValue2;
                    id2Var.i0 = (-ec2Var.t) * floatValue2;
                    id2Var.k0 = (-ec2Var.u) * floatValue2;
                    id2Var.j0 = (-ec2Var.v) * floatValue2;
                } else {
                    id2Var.h0 = ((-i2) * floatValue2) - bd2Var.getAnimationOffsetX();
                    id2Var.i0 = ((-ec2Var.t) * floatValue2) - bd2Var.getAnimationOffsetX();
                    id2Var.k0 = ((-ec2Var.u) * floatValue2) - bd2Var.getTranslationY();
                    id2Var.j0 = ((-ec2Var.v) * floatValue2) - bd2Var.getTranslationY();
                }
                bd2Var.invalidate();
                break;
            case 2:
                t06 t06Var = (t06) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                t06Var.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t06Var.V0.invalidate();
                t06Var.S0.invalidate();
                t06Var.T0.invalidate();
                while (i < t06Var.V0.getChildCount()) {
                    t06Var.V0.getChildAt(i).setAlpha(((i == t06Var.X0 ? t06Var.Y0 : i == t06Var.W0 ? 1.0f - t06Var.Y0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = r53.f.getInterpolation(t06Var.Y0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * hm.L(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-hm.L(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                mz7 mz7Var = (mz7) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                mz7Var.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz7Var.M0.invalidate();
                mz7Var.J0.invalidate();
                mz7Var.K0.invalidate();
                while (i < mz7Var.M0.getChildCount()) {
                    mz7Var.M0.getChildAt(i).setAlpha(((i == mz7Var.P0 ? mz7Var.Q0 : i == mz7Var.O0 ? 1.0f - mz7Var.Q0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = r53.f.getInterpolation(mz7Var.Q0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * hm.L(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-hm.L(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                x88 x88Var = ((b88) obj3).a;
                x88Var.l3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                x88Var.invalidate();
                if (x88Var.l3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    x88Var.g3 = true;
                    try {
                        x88Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                eo8 eo8Var = (eo8) obj3;
                bo8 bo8Var = (bo8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = eo8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bo8Var.setAlpha(floatValue3);
                bo8Var.setScaleX(floatValue3);
                bo8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != eo8Var.e) {
                        childAt.setTranslationY((bo8Var.getMeasuredHeight() * animatedFraction) + (childAt == eo8Var.c ? 0.0f - (hm.L(15.0f) * animatedFraction) : (hm.L(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                lob lobVar = (lob) obj3;
                lobVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ns1) obj2).getEditField().setAlpha(lobVar.a);
                ((n22) obj).invalidate();
                break;
            default:
                owb owbVar = (owb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                im2 im2Var = (im2) obj;
                owbVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    owbVar.setDrawable(im2Var);
                    break;
                }
                break;
        }
    }
}
