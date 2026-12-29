// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jib implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jib(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                oib oibVar = (oib) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oibVar.H = floatValue;
                t1 t1Var = oibVar.c;
                t1Var.setAlpha(floatValue);
                t1Var.setScaleX(nm.V1(0.9f, 1.0f, oibVar.H));
                t1Var.setScaleY(nm.V1(0.9f, 1.0f, oibVar.H));
                oibVar.b.invalidate();
                break;
            case 1:
                bjb bjbVar = (bjb) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bjbVar.r = floatValue2;
                ubf ubfVar = bjbVar.y;
                if (ubfVar != null) {
                    ubfVar.a(Float.valueOf(Utilities.i(floatValue2, 1.0f, -1.0f)));
                }
                bjbVar.a.invalidate();
                break;
            case 2:
                ((sjb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                ((ujb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                uob uobVar = (uob) obj;
                uobVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uobVar.a.invalidate();
                break;
            case 5:
                kke kkeVar = (kke) obj;
                kkeVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kkeVar.C.invalidate();
                break;
            case 6:
                pme pmeVar = (pme) obj;
                pmeVar.getClass();
                pmeVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pmeVar.getTextView().setAlpha(pmeVar.I);
                pmeVar.requestLayout();
                pmeVar.invalidate();
                break;
            case 7:
                ooe ooeVar = (ooe) obj;
                ooeVar.getClass();
                ooeVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ooeVar.C0.invalidate();
                ooeVar.H0.invalidate();
                ooeVar.W1.setAlpha(ooeVar.t1);
                ooeVar.V1.invalidate();
                ooeVar.f1();
                break;
            case 8:
                ooe ooeVar2 = (ooe) ((sv8) obj).b;
                ooeVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ooeVar2.C0.invalidate();
                ooeVar2.H0.invalidate();
                ooeVar2.W1.setAlpha(ooeVar2.t1);
                ooeVar2.V1.invalidate();
                ooeVar2.f1();
                break;
            case 9:
                qoe qoeVar = (qoe) ((dp3) ((hb) obj).b).b;
                qoeVar.getTransitionParams().N1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qoeVar.invalidate();
                break;
            case 10:
                zoe zoeVar = (zoe) obj;
                zoeVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zoeVar.invalidate();
                break;
            case 11:
                eve eveVar = (eve) obj;
                eveVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = eveVar.a.getChildCount();
                while (r2 < childCount) {
                    int U = RecyclerView.U(eveVar.a.getChildAt(r2));
                    int i = eveVar.d.e;
                    if (U < i || i <= 0) {
                        eveVar.a.getChildAt(r2).setAlpha(1.0f);
                    } else {
                        eveVar.a.getChildAt(r2).setAlpha(eveVar.I);
                    }
                    r2++;
                }
                break;
            case 12:
                awe aweVar = (awe) obj;
                aweVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aweVar.invalidate();
                break;
            case 13:
                xxe xxeVar = (xxe) obj;
                xxeVar.getClass();
                xxeVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 14:
                uxe uxeVar = (uxe) obj;
                uxeVar.n5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uxeVar.o0();
                break;
            case 15:
                ((vxe) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                rze rzeVar = (rze) obj;
                rzeVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rzeVar.m();
                break;
            case 17:
                ((r0f) obj).g(valueAnimator);
                break;
            case 18:
                n4f n4fVar = (n4f) obj;
                n4fVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n4fVar.invalidate();
                break;
            case 19:
                ((i6f) obj).D0(valueAnimator);
                break;
            case 20:
                v8f v8fVar = (v8f) obj;
                v8fVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v8fVar.f0 = valueAnimator.getAnimatedFraction();
                v8fVar.invalidate();
                break;
            case 21:
                abf abfVar = (abf) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abfVar.b = floatValue3;
                abfVar.setTranslationY(floatValue3);
                break;
            case 22:
                pjf pjfVar = (pjf) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pjfVar.setAnimationIdicatorProgress(floatValue4);
                ojf ojfVar = pjfVar.H;
                if (ojfVar != null) {
                    ojfVar.a(floatValue4);
                    break;
                }
                break;
            case 23:
                skf skfVar = (skf) obj;
                skfVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                skfVar.invalidate();
                break;
            case 24:
                jlf jlfVar = (jlf) obj;
                jlfVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jlfVar.x();
                break;
            case 25:
                amf amfVar = (amf) obj;
                amfVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                amfVar.b.invalidate();
                break;
            case 26:
                lrf lrfVar = (lrf) obj;
                lrfVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lrfVar.invalidate();
                break;
            case 27:
                urf urfVar = (urf) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urfVar.c.setRotationY(floatValue5);
                boolean z = floatValue5 > 90.0f;
                urfVar.d.setVisibility(z ? 4 : 0);
                urfVar.e.setVisibility(z ? 0 : 4);
                break;
            case 28:
                qsf qsfVar = (qsf) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                osf osfVar = qsfVar.q;
                btf btfVar = qsfVar.i;
                RectF rectF = qsfVar.n;
                RectF rectF2 = qsfVar.o;
                if (!qsfVar.v) {
                    qsfVar.e();
                    float interpolation = qsfVar.k.getInterpolation(Math.min(1.0f, floatValue6 * 2.0f));
                    w22 w22Var = qsfVar.c;
                    if (w22Var != null) {
                        w22Var.V0(interpolation);
                    } else {
                        qsfVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (qsfVar.p != null && !rectF2.isEmpty()) {
                        xh2 W6 = qsfVar.e.W6(qsfVar.f);
                        xh2 xh2Var = qsfVar.p;
                        if (W6 != xh2Var) {
                            xh2Var.H0.q(false);
                            qsfVar.p = W6;
                        } else {
                            W6 = xh2Var;
                        }
                        if (W6 != null && !qsfVar.s) {
                            W6.H0.q(true);
                            zpf zpfVar = qsfVar.p.H0.m;
                            if (zpfVar != null && zpfVar.isAttachedToWindow()) {
                                rectF2.set(qsfVar.c(zpfVar));
                                qsfVar.r = floatValue6;
                                float j = eu2.j(floatValue6, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = mob.B(j, 2.0f, 3.0f, j * j);
                                btfVar.setAlpha((1.0f - B) * qsfVar.l);
                                osfVar.setAlpha(B);
                                qsfVar.d();
                                float f = 1.0f - floatValue6;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - nm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue6;
                                float f4 = floatValue6 * floatValue6;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                qsfVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue6) + rectF.width());
                                if (floatValue6 < 0.92f) {
                                    qsfVar.j.g(centerX2, centerY);
                                }
                                qsfVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                btfVar.setAlpha(0.0f);
                                osfVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            btfVar.setAlpha(0.0f);
                            osfVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            default:
                btf btfVar2 = (btf) obj;
                btfVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                btfVar2.b();
                break;
        }
    }
}
