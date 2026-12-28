// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.s;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ja6(Object obj, byte b) {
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
                pf6 pf6Var = (pf6) obj;
                pf6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf6Var.invalidateSelf();
                break;
            case 2:
                qd8 qd8Var = (qd8) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd8Var.c.setAlpha(floatValue2);
                qd8Var.a.setAlpha(nm.V1(0.0f, 0.5f, floatValue2));
                qd8Var.invalidate();
                break;
            case 3:
                ((kg6) obj).invalidate();
                break;
            case 4:
                dg6 dg6Var = (dg6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = dg6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (nm.V1(dg6Var.f, 1.0f, floatValue3) * 255.0f));
                    dg6Var.h.invalidate();
                    break;
                }
                break;
            case 5:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dg6 dg6Var2 = (dg6) ((ti4) obj).b;
                Drawable drawable2 = dg6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (nm.V1(1.0f, dg6Var2.f, floatValue4) * 255.0f));
                    dg6Var2.h.invalidate();
                    break;
                }
                break;
            case 6:
                ((qj6) obj).D0();
                break;
            case 7:
                ((qk8) obj).O.i0.invalidate();
                break;
            case 8:
                fd7 fd7Var = (fd7) obj;
                fd7Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd7Var.invalidate();
                break;
            case 9:
                ((dq7) obj).invalidate();
                break;
            case 10:
                hx7 hx7Var = (hx7) obj;
                hx7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                hx7Var.invalidate();
                break;
            case 11:
                v38 v38Var = (v38) obj;
                v38Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v38Var.invalidate();
                break;
            case 12:
                j48 j48Var = (j48) obj;
                j48Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j48Var.invalidate();
                break;
            case 13:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue5);
                passcodeActivity.w.setTranslationY((1.0f - floatValue5) * nm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                break;
            case 14:
                a88 a88Var = ((t78) obj).d;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a88Var.e0 = floatValue6;
                a88Var.h(floatValue6);
                break;
            case 15:
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((ye8) obj).c;
                textViewArr[0].setAlpha(floatValue7);
                float f = 1.0f - floatValue7;
                textViewArr[0].setTranslationY((-nm.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue7 * nm.M(4.0f));
                break;
            case 16:
                ((lg8) obj).c();
                break;
            case 17:
                PhotoViewer photoViewer = ((tk8) obj).d;
                photoViewer.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.X1.invalidate();
                break;
            case 18:
                PhotoViewer photoViewer2 = ((tk8) obj).d;
                photoViewer2.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.X1.invalidate();
                break;
            case 19:
                ((PhotoViewer) ((vk8) obj).b).X1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 20:
                PhotoViewer photoViewer3 = ((s) obj).r;
                photoViewer3.o6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.I0();
                break;
            case 21:
                ((il8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                om8 om8Var = (om8) obj;
                om8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                om8Var.f();
                break;
            case 23:
                zm8 zm8Var = (zm8) obj;
                zm8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zm8Var.invalidate();
                break;
            case 24:
                eo2 eo2Var = (eo2) obj;
                eo2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eo2Var.invalidate();
                break;
            case 25:
                ct8 ct8Var = (ct8) obj;
                ct8Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ct8Var.n.invalidate();
                at8 at8Var = ct8Var.r;
                if (at8Var != null) {
                    at8Var.invalidate();
                    break;
                }
                break;
            case 26:
                wu8 wu8Var = (wu8) obj;
                wu8Var.getClass();
                wu8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu8Var.e();
                break;
            case 27:
                vu8 vu8Var = (vu8) obj;
                vu8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vu8Var.invalidate();
                break;
            case 28:
                hhf hhfVar = (hhf) obj;
                hhfVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (nm.q.x - nm.M(36.0f)) - nm.M(52.0f);
                pw8 pw8Var = hhfVar.c;
                pw8Var.getLayoutParams().width = nm.M(52.0f) + ((int) (M * hhfVar.I));
                pw8Var.requestLayout();
                break;
            default:
                ProfileActivity profileActivity = ((my8) obj).o2;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g4();
                break;
        }
    }
}
