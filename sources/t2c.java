// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t2c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t2c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a3c a3cVar = (a3c) obj;
                a3cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = a3cVar.a.getChildCount();
                while (r6 < childCount) {
                    int S = RecyclerView.S(a3cVar.a.getChildAt(r6));
                    int i = a3cVar.d.e;
                    if (S < i || i <= 0) {
                        a3cVar.a.getChildAt(r6).setAlpha(1.0f);
                    } else {
                        a3cVar.a.getChildAt(r6).setAlpha(a3cVar.F);
                    }
                    r6++;
                }
                break;
            case 1:
                u3c u3cVar = (u3c) obj;
                u3cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u3cVar.invalidate();
                break;
            case 2:
                r5c r5cVar = (r5c) obj;
                r5cVar.getClass();
                r5cVar.W0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                o5c o5cVar = (o5c) obj;
                o5cVar.k5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o5cVar.o0();
                break;
            case 4:
                ((p5c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                j7c j7cVar = (j7c) obj;
                j7cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j7cVar.m();
                break;
            case 6:
                ((j8c) obj).g(valueAnimator);
                break;
            case 7:
                mbc mbcVar = (mbc) obj;
                mbcVar.v0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mbcVar.invalidate();
                break;
            case 8:
                yfc yfcVar = (yfc) obj;
                yfcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yfcVar.invalidate();
                break;
            case 9:
                whc whcVar = (whc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                whcVar.b = floatValue;
                whcVar.setTranslationY(floatValue);
                break;
            case 10:
                voc vocVar = (voc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vocVar.setAnimationIdicatorProgress(floatValue2);
                uoc uocVar = vocVar.E;
                if (uocVar != null) {
                    uocVar.a(floatValue2);
                    break;
                }
                break;
            case 11:
                xpc xpcVar = (xpc) obj;
                xpcVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xpcVar.invalidate();
                break;
            case 12:
                qqc qqcVar = (qqc) obj;
                qqcVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qqcVar.x();
                break;
            case 13:
                hrc hrcVar = (hrc) obj;
                hrcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hrcVar.b.invalidate();
                break;
            case 14:
                owc owcVar = (owc) obj;
                owcVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                owcVar.invalidate();
                break;
            case 15:
                wwc wwcVar = (wwc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wwcVar.c.setRotationY(floatValue3);
                boolean z = floatValue3 > 90.0f;
                wwcVar.d.setVisibility(z ? 4 : 0);
                wwcVar.e.setVisibility(z ? 0 : 4);
                break;
            case 16:
                txc txcVar = (txc) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rxc rxcVar = txcVar.q;
                fyc fycVar = txcVar.i;
                RectF rectF = txcVar.n;
                RectF rectF2 = txcVar.o;
                if (!txcVar.v) {
                    txcVar.e();
                    float interpolation = txcVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    x22 x22Var = txcVar.c;
                    if (x22Var != null) {
                        x22Var.V0(interpolation);
                    } else {
                        txcVar.b.setTranslationY(r12.getHeight() * interpolation);
                    }
                    if (txcVar.p != null && !rectF2.isEmpty()) {
                        fm1 M6 = txcVar.e.M6(txcVar.f);
                        fm1 fm1Var = txcVar.p;
                        if (M6 != fm1Var) {
                            fm1Var.J0.i(false);
                            txcVar.p = M6;
                        } else {
                            M6 = fm1Var;
                        }
                        if (M6 != null && !txcVar.s) {
                            M6.J0.i(true);
                            cvc cvcVar = txcVar.p.J0.m;
                            if (cvcVar != null && cvcVar.isAttachedToWindow()) {
                                rectF2.set(txcVar.c(cvcVar));
                                txcVar.r = floatValue4;
                                float max = Math.max(0.0f, Math.min(1.0f, (floatValue4 - 0.25f) / 0.5f));
                                float z2 = zzb.z(max, 2.0f, 3.0f, max * max);
                                fycVar.setAlpha((1.0f - z2) * txcVar.l);
                                rxcVar.setAlpha(z2);
                                txcVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - pl.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                txcVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    txcVar.j.g(centerX2, centerY);
                                }
                                txcVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                fycVar.setAlpha(0.0f);
                                rxcVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            fycVar.setAlpha(0.0f);
                            rxcVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            case 17:
                fyc fycVar2 = (fyc) obj;
                fycVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fycVar2.b();
                break;
            case 18:
                ((syc) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 19:
                rzc rzcVar = (rzc) obj;
                rzcVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rzcVar.invalidate();
                break;
            case 20:
                tzc tzcVar = (tzc) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                tzcVar.w = f5.floatValue();
                tzcVar.f.a(f5);
                View view = tzcVar.a;
                view.setAlpha(1.0f - tzc.c(0.05f, 0.45f, tzcVar.w));
                view.setScaleX(1.0f - (tzcVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = tzcVar.b;
                editTextBoldCursor.setAlpha(tzc.c(0.3f, 0.9f, tzcVar.w));
                editTextBoldCursor.setTranslationX((1.0f - tzcVar.w) * a10.d(80.0f, tzcVar.getWidth(), 0));
                tzcVar.invalidate();
                break;
            case 21:
                ((k0d) obj).y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                j0d j0dVar = (j0d) obj;
                j0dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j0dVar.c();
                break;
            case 23:
                w0d w0dVar = (w0d) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF3 = w0dVar.n;
                RectF rectF4 = w0dVar.o;
                if (!w0dVar.s) {
                    w0dVar.e();
                    float interpolation2 = w0dVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    x22 x22Var2 = w0dVar.a;
                    if (x22Var2 != null) {
                        x22Var2.V0(interpolation2);
                    } else {
                        w0dVar.c.setTranslationY(r8.getHeight() * interpolation2);
                    }
                    if (w0dVar.p != null && !rectF4.isEmpty()) {
                        fyc pendingDiamond = w0dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            j8c j8cVar = w0dVar.p;
                            TL_wallet.walletTransaction wallettransaction = w0dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = j8cVar.W;
                            if (wallettransaction2 != null && h8c.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF4.set(w0dVar.d(pendingDiamond));
                            }
                        }
                        float f6 = 1.0f - floatValue5;
                        float centerX3 = ((rectF4.centerX() - rectF3.centerX()) * 0.35f) + rectF3.centerX();
                        float min2 = Math.min(rectF3.centerY(), rectF4.centerY()) - pl.M(150.0f);
                        float f7 = f6 * f6;
                        float f8 = f6 * 2.0f * floatValue5;
                        float f9 = floatValue5 * floatValue5;
                        float centerX4 = (rectF4.centerX() * f9) + (centerX3 * f8) + (rectF3.centerX() * f7);
                        float centerY2 = (rectF4.centerY() * f9) + (f8 * min2) + (rectF3.centerY() * f7);
                        w0dVar.c(centerX4, centerY2, ((rectF4.width() - rectF3.width()) * floatValue5) + rectF3.width());
                        if (floatValue5 < 0.92f) {
                            w0dVar.j.g(centerX4, centerY2);
                        }
                        w0dVar.h.invalidate();
                        break;
                    }
                }
                break;
            case 24:
                u3d u3dVar = (u3d) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u3dVar.V = floatValue6;
                u3dVar.W.setAlpha(floatValue6);
                u3dVar.invalidate();
                break;
            default:
                ju juVar = (ju) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                juVar.b0 = floatValue7;
                juVar.j(floatValue7);
                juVar.c0.setAlpha(juVar.b0);
                juVar.S.setTranslationX(pl.M(56.0f) * juVar.b0);
                juVar.P.setTranslationX(pl.M(112.0f) * juVar.b0);
                juVar.invalidate();
                break;
        }
    }
}
