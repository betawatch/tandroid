// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jg6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i = LimitPreviewView.s0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.f0 = floatValue < 0.5f ? (floatValue / 0.5f) * (-7.0f) : (1.0f - ((floatValue - 0.5f) / 0.5f)) * (-7.0f);
                break;
            case 1:
                tl6 tl6Var = (tl6) obj;
                tl6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl6Var.invalidateSelf();
                break;
            case 2:
                tk8 tk8Var = (tk8) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tk8Var.c.setAlpha(floatValue2);
                tk8Var.a.setAlpha(an.V1(0.0f, 0.5f, floatValue2));
                tk8Var.invalidate();
                break;
            case 3:
                ((om6) obj).invalidate();
                break;
            case 4:
                hm6 hm6Var = (hm6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = hm6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (an.V1(hm6Var.f, 1.0f, floatValue3) * 255.0f));
                    hm6Var.h.invalidate();
                    break;
                }
                break;
            case 5:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hm6 hm6Var2 = (hm6) ((io4) obj).b;
                Drawable drawable2 = hm6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (an.V1(1.0f, hm6Var2.f, floatValue4) * 255.0f));
                    hm6Var2.h.invalidate();
                    break;
                }
                break;
            case 6:
                ((vp6) obj).D0();
                break;
            case 7:
                ((as8) obj).O.i0.invalidate();
                break;
            case 8:
                uj7 uj7Var = (uj7) obj;
                uj7Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uj7Var.invalidate();
                break;
            case 9:
                ((tw7) obj).invalidate();
                break;
            case 10:
                y38 y38Var = (y38) obj;
                y38Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                y38Var.invalidate();
                break;
            case 11:
                oa8 oa8Var = (oa8) obj;
                oa8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oa8Var.invalidate();
                break;
            case 12:
                db8 db8Var = (db8) obj;
                db8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                db8Var.invalidate();
                break;
            case 13:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue5);
                passcodeActivity.w.setTranslationY((1.0f - floatValue5) * an.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                break;
            case 14:
                ve8 ve8Var = ((oe8) obj).d;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ve8Var.e0 = floatValue6;
                ve8Var.h(floatValue6);
                break;
            case 15:
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((cm8) obj).c;
                textViewArr[0].setAlpha(floatValue7);
                float f = 1.0f - floatValue7;
                textViewArr[0].setTranslationY((-an.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue7 * an.M(4.0f));
                break;
            case 16:
                ((un8) obj).c();
                break;
            case 17:
                PhotoViewer photoViewer = ((ds8) obj).d;
                photoViewer.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.X1.invalidate();
                break;
            case 18:
                PhotoViewer photoViewer2 = ((ds8) obj).d;
                photoViewer2.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.X1.invalidate();
                break;
            case 19:
                ((PhotoViewer) ((fs8) obj).b).X1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 20:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.o6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.I0();
                break;
            case 21:
                ((ts8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                yt8 yt8Var = (yt8) obj;
                yt8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yt8Var.f();
                break;
            case 23:
                ju8 ju8Var = (ju8) obj;
                ju8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ju8Var.invalidate();
                break;
            case 24:
                sq2 sq2Var = (sq2) obj;
                sq2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq2Var.invalidate();
                break;
            case 25:
                n09 n09Var = (n09) obj;
                n09Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n09Var.n.invalidate();
                l09 l09Var = n09Var.r;
                if (l09Var != null) {
                    l09Var.invalidate();
                    break;
                }
                break;
            case 26:
                j29 j29Var = (j29) obj;
                j29Var.getClass();
                j29Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j29Var.e();
                break;
            case 27:
                i29 i29Var = (i29) obj;
                i29Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i29Var.invalidate();
                break;
            case 28:
                dpe dpeVar = (dpe) obj;
                dpeVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (an.q.x - an.M(36.0f)) - an.M(52.0f);
                d49 d49Var = dpeVar.c;
                d49Var.getLayoutParams().width = an.M(52.0f) + ((int) (M * dpeVar.I));
                d49Var.requestLayout();
                break;
            default:
                ProfileActivity profileActivity = ((b69) obj).o2;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g4();
                break;
        }
    }
}
