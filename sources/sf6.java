// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sf6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hg6) obj).invalidate();
                break;
            case 1:
                ag6 ag6Var = (ag6) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = ag6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (bm.U1(ag6Var.f, 1.0f, floatValue) * 255.0f));
                    ag6Var.h.invalidate();
                    break;
                }
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag6 ag6Var2 = (ag6) ((px4) obj).b;
                Drawable drawable2 = ag6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (bm.U1(1.0f, ag6Var2.f, floatValue2) * 255.0f));
                    ag6Var2.h.invalidate();
                    break;
                }
                break;
            case 3:
                ((nj6) obj).w0();
                break;
            case 4:
                ((xk8) obj).L.f0.invalidate();
                break;
            case 5:
                nd7 nd7Var = (nd7) obj;
                nd7Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nd7Var.invalidate();
                break;
            case 6:
                ((yp7) obj).invalidate();
                break;
            case 7:
                zw7 zw7Var = (zw7) obj;
                zw7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                zw7Var.invalidate();
                break;
            case 8:
                n38 n38Var = (n38) obj;
                n38Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n38Var.invalidate();
                break;
            case 9:
                d48 d48Var = (d48) obj;
                d48Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d48Var.invalidate();
                break;
            case 10:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue3);
                passcodeActivity.w.setTranslationY((1.0f - floatValue3) * bm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                break;
            case 11:
                t78 t78Var = ((m78) obj).d;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t78Var.b0 = floatValue4;
                t78Var.h(floatValue4);
                break;
            case 12:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((bf8) obj).c;
                textViewArr[0].setAlpha(floatValue5);
                float f = 1.0f - floatValue5;
                textViewArr[0].setTranslationY((-bm.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue5 * bm.M(4.0f));
                break;
            case 13:
                ((tg8) obj).b();
                break;
            case 14:
                PhotoViewer photoViewer = ((al8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                break;
            case 15:
                PhotoViewer photoViewer2 = ((al8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                break;
            case 16:
                ((PhotoViewer) ((cl8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 17:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                break;
            case 18:
                ((sl8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 19:
                xm8 xm8Var = (xm8) obj;
                xm8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xm8Var.f();
                break;
            case 20:
                in8 in8Var = (in8) obj;
                in8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                in8Var.invalidate();
                break;
            case 21:
                uo2 uo2Var = (uo2) obj;
                uo2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo2Var.invalidate();
                break;
            case 22:
                it8 it8Var = (it8) obj;
                it8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                it8Var.f.invalidate();
                gt8 gt8Var = it8Var.h;
                if (gt8Var != null) {
                    gt8Var.invalidate();
                    break;
                }
                break;
            case 23:
                ev8 ev8Var = (ev8) obj;
                ev8Var.getClass();
                ev8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ev8Var.e();
                break;
            case 24:
                dv8 dv8Var = (dv8) obj;
                dv8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dv8Var.invalidate();
                break;
            case 25:
                quc qucVar = (quc) obj;
                qucVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                yw8 yw8Var = qucVar.c;
                yw8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M * qucVar.F));
                yw8Var.requestLayout();
                break;
            case 26:
                ProfileActivity profileActivity = ((wy8) obj).D2;
                RectF rectF = ProfileActivity.s7;
                profileActivity.U3();
                break;
            case 27:
                ((zy8) obj).G.a.invalidate();
                break;
            case 28:
                a19 a19Var = (a19) obj;
                float[] fArr = a19Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                a19Var.G = animatedFraction;
                a19Var.e(true, bm.V1(animatedFraction, fArr));
                break;
            default:
                b19 b19Var = (b19) obj;
                float V1 = bm.V1(valueAnimator.getAnimatedFraction(), b19Var.e);
                ProfileActivity profileActivity2 = b19Var.n;
                iva ivaVar = profileActivity2.U0;
                if (ivaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - V1;
                    ivaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                b19Var.setScaleX(V1);
                b19Var.setScaleY(V1);
                b19Var.setAlpha(V1);
                break;
        }
    }
}
