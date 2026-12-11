// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pmb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pmb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qmb qmbVar = (qmb) obj;
                qmbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.a.invalidate();
                break;
            case 1:
                xub xubVar = (xub) obj;
                xubVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xubVar.C.invalidate();
                break;
            case 2:
                zyb zybVar = (zyb) obj;
                zybVar.getClass();
                zybVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zybVar.z0.invalidate();
                zybVar.E0.invalidate();
                zybVar.T1.setAlpha(zybVar.q1);
                zybVar.S1.invalidate();
                zybVar.Y0();
                break;
            case 3:
                zyb zybVar2 = ((oyb) obj).a;
                zybVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zybVar2.z0.invalidate();
                zybVar2.E0.invalidate();
                zybVar2.T1.setAlpha(zybVar2.q1);
                zybVar2.S1.invalidate();
                zybVar2.Y0();
                break;
            case 4:
                bzb bzbVar = (bzb) ((do3) ((ib) obj).b).b;
                bzbVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bzbVar.invalidate();
                break;
            case 5:
                jzb jzbVar = (jzb) obj;
                jzbVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jzbVar.invalidate();
                break;
            case 6:
                j5c j5cVar = (j5c) obj;
                j5cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = j5cVar.a.getChildCount();
                while (r3 < childCount) {
                    int S = RecyclerView.S(j5cVar.a.getChildAt(r3));
                    int i = j5cVar.d.e;
                    if (S < i || i <= 0) {
                        j5cVar.a.getChildAt(r3).setAlpha(1.0f);
                    } else {
                        j5cVar.a.getChildAt(r3).setAlpha(j5cVar.F);
                    }
                    r3++;
                }
                break;
            case 7:
                d6c d6cVar = (d6c) obj;
                d6cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d6cVar.invalidate();
                break;
            case 8:
                z7c z7cVar = (z7c) obj;
                z7cVar.getClass();
                z7cVar.X0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                w7c w7cVar = (w7c) obj;
                w7cVar.j5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w7cVar.m0();
                break;
            case 10:
                ((x7c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                r9c r9cVar = (r9c) obj;
                r9cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r9cVar.m();
                break;
            case 12:
                ((rac) obj).g(valueAnimator);
                break;
            case 13:
                vdc vdcVar = (vdc) obj;
                vdcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vdcVar.invalidate();
                break;
            case 14:
                ((tfc) obj).w0(valueAnimator);
                break;
            case 15:
                eic eicVar = (eic) obj;
                eicVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eicVar.c0 = valueAnimator.getAnimatedFraction();
                eicVar.invalidate();
                break;
            case 16:
                bkc bkcVar = (bkc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bkcVar.b = floatValue;
                bkcVar.setTranslationY(floatValue);
                break;
            case 17:
                brc brcVar = (brc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                brcVar.setAnimationIdicatorProgress(floatValue2);
                arc arcVar = brcVar.E;
                if (arcVar != null) {
                    arcVar.a(floatValue2);
                    break;
                }
                break;
            case 18:
                dsc dscVar = (dsc) obj;
                dscVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dscVar.invalidate();
                break;
            case 19:
                vsc vscVar = (vsc) obj;
                vscVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vscVar.x();
                break;
            case 20:
                mtc mtcVar = (mtc) obj;
                mtcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mtcVar.b.invalidate();
                break;
            case 21:
                xyc xycVar = (xyc) obj;
                xycVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xycVar.invalidate();
                break;
            case 22:
                fzc fzcVar = (fzc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fzcVar.c.setRotationY(floatValue3);
                boolean z = floatValue3 > 90.0f;
                fzcVar.d.setVisibility(z ? 4 : 0);
                fzcVar.e.setVisibility(z ? 0 : 4);
                break;
            case 23:
                b0d b0dVar = (b0d) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zzc zzcVar = b0dVar.q;
                m0d m0dVar = b0dVar.i;
                RectF rectF = b0dVar.n;
                RectF rectF2 = b0dVar.o;
                if (!b0dVar.v) {
                    b0dVar.e();
                    float interpolation = b0dVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    b32 b32Var = b0dVar.c;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        b0dVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (b0dVar.p != null && !rectF2.isEmpty()) {
                        mm1 N6 = b0dVar.e.N6(b0dVar.f);
                        mm1 mm1Var = b0dVar.p;
                        if (N6 != mm1Var) {
                            mm1Var.I0.i(false);
                            b0dVar.p = N6;
                        } else {
                            N6 = mm1Var;
                        }
                        if (N6 != null && !b0dVar.s) {
                            N6.I0.i(true);
                            jxc jxcVar = b0dVar.p.I0.m;
                            if (jxcVar != null && jxcVar.isAttachedToWindow()) {
                                rectF2.set(b0dVar.c(jxcVar));
                                b0dVar.r = floatValue4;
                                float h = ku2.h(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = gwb.B(h, 2.0f, 3.0f, h * h);
                                m0dVar.setAlpha((1.0f - B) * b0dVar.l);
                                zzcVar.setAlpha(B);
                                b0dVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - am.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                b0dVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    b0dVar.j.g(centerX2, centerY);
                                }
                                b0dVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                m0dVar.setAlpha(0.0f);
                                zzcVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            m0dVar.setAlpha(0.0f);
                            zzcVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            case 24:
                m0d m0dVar2 = (m0d) obj;
                m0dVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m0dVar2.b();
                break;
            case 25:
                ((y0d) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 26:
                w1d w1dVar = (w1d) obj;
                w1dVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w1dVar.invalidate();
                break;
            case 27:
                y1d y1dVar = (y1d) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                y1dVar.w = f5.floatValue();
                y1dVar.f.a(f5);
                View view = y1dVar.a;
                view.setAlpha(1.0f - y1d.c(0.05f, 0.45f, y1dVar.w));
                view.setScaleX(1.0f - (y1dVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = y1dVar.b;
                editTextBoldCursor.setAlpha(y1d.c(0.3f, 0.9f, y1dVar.w));
                editTextBoldCursor.setTranslationX((1.0f - y1dVar.w) * j10.d(80.0f, y1dVar.getWidth(), 0));
                y1dVar.invalidate();
                break;
            case 28:
                ((p2d) obj).z0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                o2d o2dVar = (o2d) obj;
                o2dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o2dVar.c();
                break;
        }
    }
}
