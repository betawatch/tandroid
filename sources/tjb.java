// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tjb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tjb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vjb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                iob iobVar = (iob) obj;
                iobVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iobVar.a.invalidate();
                break;
            case 2:
                rwb rwbVar = (rwb) obj;
                rwbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rwbVar.C.invalidate();
                break;
            case 3:
                tyb tybVar = (tyb) obj;
                tybVar.getClass();
                tybVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tybVar.getTextView().setAlpha(tybVar.F);
                tybVar.requestLayout();
                tybVar.invalidate();
                break;
            case 4:
                w0c w0cVar = (w0c) obj;
                w0cVar.getClass();
                w0cVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w0cVar.z0.invalidate();
                w0cVar.E0.invalidate();
                w0cVar.T1.setAlpha(w0cVar.q1);
                w0cVar.S1.invalidate();
                w0cVar.Y0();
                break;
            case 5:
                w0c w0cVar2 = ((l0c) obj).a;
                w0cVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w0cVar2.z0.invalidate();
                w0cVar2.E0.invalidate();
                w0cVar2.T1.setAlpha(w0cVar2.q1);
                w0cVar2.S1.invalidate();
                w0cVar2.Y0();
                break;
            case 6:
                y0c y0cVar = (y0c) ((qo3) ((jb) obj).b).b;
                y0cVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y0cVar.invalidate();
                break;
            case 7:
                h1c h1cVar = (h1c) obj;
                h1cVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h1cVar.invalidate();
                break;
            case 8:
                j7c j7cVar = (j7c) obj;
                j7cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = j7cVar.a.getChildCount();
                while (r3 < childCount) {
                    int T = RecyclerView.T(j7cVar.a.getChildAt(r3));
                    int i = j7cVar.d.e;
                    if (T < i || i <= 0) {
                        j7cVar.a.getChildAt(r3).setAlpha(1.0f);
                    } else {
                        j7cVar.a.getChildAt(r3).setAlpha(j7cVar.F);
                    }
                    r3++;
                }
                break;
            case 9:
                d8c d8cVar = (d8c) obj;
                d8cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d8cVar.invalidate();
                break;
            case 10:
                z9c z9cVar = (z9c) obj;
                z9cVar.getClass();
                z9cVar.X0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                w9c w9cVar = (w9c) obj;
                w9cVar.j5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w9cVar.n0();
                break;
            case 12:
                ((x9c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                rbc rbcVar = (rbc) obj;
                rbcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rbcVar.m();
                break;
            case 14:
                ((rcc) obj).g(valueAnimator);
                break;
            case 15:
                vfc vfcVar = (vfc) obj;
                vfcVar.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vfcVar.invalidate();
                break;
            case 16:
                ((thc) obj).w0(valueAnimator);
                break;
            case 17:
                ekc ekcVar = (ekc) obj;
                ekcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ekcVar.c0 = valueAnimator.getAnimatedFraction();
                ekcVar.invalidate();
                break;
            case 18:
                bmc bmcVar = (bmc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bmcVar.b = floatValue;
                bmcVar.setTranslationY(floatValue);
                break;
            case 19:
                ctc ctcVar = (ctc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ctcVar.setAnimationIdicatorProgress(floatValue2);
                btc btcVar = ctcVar.E;
                if (btcVar != null) {
                    btcVar.a(floatValue2);
                    break;
                }
                break;
            case 20:
                euc eucVar = (euc) obj;
                eucVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eucVar.invalidate();
                break;
            case 21:
                wuc wucVar = (wuc) obj;
                wucVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wucVar.x();
                break;
            case 22:
                nvc nvcVar = (nvc) obj;
                nvcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvcVar.b.invalidate();
                break;
            case 23:
                y0d y0dVar = (y0d) obj;
                y0dVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y0dVar.invalidate();
                break;
            case 24:
                g1d g1dVar = (g1d) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g1dVar.c.setRotationY(floatValue3);
                boolean z = floatValue3 > 90.0f;
                g1dVar.d.setVisibility(z ? 4 : 0);
                g1dVar.e.setVisibility(z ? 0 : 4);
                break;
            case 25:
                c2d c2dVar = (c2d) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a2d a2dVar = c2dVar.q;
                o2d o2dVar = c2dVar.i;
                RectF rectF = c2dVar.n;
                RectF rectF2 = c2dVar.o;
                if (!c2dVar.v) {
                    c2dVar.e();
                    float interpolation = c2dVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    b32 b32Var = c2dVar.c;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        c2dVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (c2dVar.p != null && !rectF2.isEmpty()) {
                        li2 L6 = c2dVar.e.L6(c2dVar.f);
                        li2 li2Var = c2dVar.p;
                        if (L6 != li2Var) {
                            li2Var.E0.q(false);
                            c2dVar.p = L6;
                        } else {
                            L6 = li2Var;
                        }
                        if (L6 != null && !c2dVar.s) {
                            L6.E0.q(true);
                            lzc lzcVar = c2dVar.p.E0.m;
                            if (lzcVar != null && lzcVar.isAttachedToWindow()) {
                                rectF2.set(c2dVar.c(lzcVar));
                                c2dVar.r = floatValue4;
                                float g = zu2.g(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float z2 = j4c.z(g, 2.0f, 3.0f, g * g);
                                o2dVar.setAlpha((1.0f - z2) * c2dVar.l);
                                a2dVar.setAlpha(z2);
                                c2dVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - bm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                c2dVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    c2dVar.j.g(centerX2, centerY);
                                }
                                c2dVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                o2dVar.setAlpha(0.0f);
                                a2dVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            o2dVar.setAlpha(0.0f);
                            a2dVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            case 26:
                o2d o2dVar2 = (o2d) obj;
                o2dVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o2dVar2.b();
                break;
            case 27:
                ((b3d) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 28:
                a4d a4dVar = (a4d) obj;
                a4dVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a4dVar.invalidate();
                break;
            default:
                c4d c4dVar = (c4d) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                c4dVar.w = f5.floatValue();
                c4dVar.f.a(f5);
                View view = c4dVar.a;
                view.setAlpha(1.0f - c4d.c(0.05f, 0.45f, c4dVar.w));
                view.setScaleX(1.0f - (c4dVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = c4dVar.b;
                editTextBoldCursor.setAlpha(c4d.c(0.3f, 0.9f, c4dVar.w));
                editTextBoldCursor.setTranslationX((1.0f - c4dVar.w) * o40.d(80.0f, c4dVar.getWidth(), 0));
                c4dVar.invalidate();
                break;
        }
    }
}
