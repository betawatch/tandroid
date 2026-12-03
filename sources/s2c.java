// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s2c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s2c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z2c z2cVar = (z2c) obj;
                z2cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = z2cVar.a.getChildCount();
                while (r6 < childCount) {
                    int S = RecyclerView.S(z2cVar.a.getChildAt(r6));
                    int i = z2cVar.d.e;
                    if (S < i || i <= 0) {
                        z2cVar.a.getChildAt(r6).setAlpha(1.0f);
                    } else {
                        z2cVar.a.getChildAt(r6).setAlpha(z2cVar.F);
                    }
                    r6++;
                }
                break;
            case 1:
                t3c t3cVar = (t3c) obj;
                t3cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t3cVar.invalidate();
                break;
            case 2:
                q5c q5cVar = (q5c) obj;
                q5cVar.getClass();
                q5cVar.W0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                n5c n5cVar = (n5c) obj;
                n5cVar.k5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n5cVar.o0();
                break;
            case 4:
                ((o5c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                i7c i7cVar = (i7c) obj;
                i7cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i7cVar.m();
                break;
            case 6:
                ((i8c) obj).g(valueAnimator);
                break;
            case 7:
                lbc lbcVar = (lbc) obj;
                lbcVar.v0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lbcVar.invalidate();
                break;
            case 8:
                xfc xfcVar = (xfc) obj;
                xfcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xfcVar.invalidate();
                break;
            case 9:
                vhc vhcVar = (vhc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vhcVar.b = floatValue;
                vhcVar.setTranslationY(floatValue);
                break;
            case 10:
                uoc uocVar = (uoc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uocVar.setAnimationIdicatorProgress(floatValue2);
                toc tocVar = uocVar.E;
                if (tocVar != null) {
                    tocVar.a(floatValue2);
                    break;
                }
                break;
            case 11:
                wpc wpcVar = (wpc) obj;
                wpcVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wpcVar.invalidate();
                break;
            case 12:
                pqc pqcVar = (pqc) obj;
                pqcVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pqcVar.x();
                break;
            case 13:
                grc grcVar = (grc) obj;
                grcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                grcVar.b.invalidate();
                break;
            case 14:
                nwc nwcVar = (nwc) obj;
                nwcVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nwcVar.invalidate();
                break;
            case 15:
                vwc vwcVar = (vwc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwcVar.c.setRotationY(floatValue3);
                boolean z = floatValue3 > 90.0f;
                vwcVar.d.setVisibility(z ? 4 : 0);
                vwcVar.e.setVisibility(z ? 0 : 4);
                break;
            case 16:
                sxc sxcVar = (sxc) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qxc qxcVar = sxcVar.q;
                eyc eycVar = sxcVar.i;
                RectF rectF = sxcVar.n;
                RectF rectF2 = sxcVar.o;
                if (!sxcVar.v) {
                    sxcVar.e();
                    float interpolation = sxcVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    w22 w22Var = sxcVar.c;
                    if (w22Var != null) {
                        w22Var.V0(interpolation);
                    } else {
                        sxcVar.b.setTranslationY(r12.getHeight() * interpolation);
                    }
                    if (sxcVar.p != null && !rectF2.isEmpty()) {
                        em1 M6 = sxcVar.e.M6(sxcVar.f);
                        em1 em1Var = sxcVar.p;
                        if (M6 != em1Var) {
                            em1Var.J0.i(false);
                            sxcVar.p = M6;
                        } else {
                            M6 = em1Var;
                        }
                        if (M6 != null && !sxcVar.s) {
                            M6.J0.i(true);
                            bvc bvcVar = sxcVar.p.J0.m;
                            if (bvcVar != null && bvcVar.isAttachedToWindow()) {
                                rectF2.set(sxcVar.c(bvcVar));
                                sxcVar.r = floatValue4;
                                float max = Math.max(0.0f, Math.min(1.0f, (floatValue4 - 0.25f) / 0.5f));
                                float B = ttb.B(max, 2.0f, 3.0f, max * max);
                                eycVar.setAlpha((1.0f - B) * sxcVar.l);
                                qxcVar.setAlpha(B);
                                sxcVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - ol.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                sxcVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    sxcVar.j.g(centerX2, centerY);
                                }
                                sxcVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                eycVar.setAlpha(0.0f);
                                qxcVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            eycVar.setAlpha(0.0f);
                            qxcVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            case 17:
                eyc eycVar2 = (eyc) obj;
                eycVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eycVar2.b();
                break;
            case 18:
                ((ryc) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 19:
                qzc qzcVar = (qzc) obj;
                qzcVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qzcVar.invalidate();
                break;
            case 20:
                szc szcVar = (szc) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                szcVar.w = f5.floatValue();
                szcVar.f.a(f5);
                View view = szcVar.a;
                view.setAlpha(1.0f - szc.c(0.05f, 0.45f, szcVar.w));
                view.setScaleX(1.0f - (szcVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = szcVar.b;
                editTextBoldCursor.setAlpha(szc.c(0.3f, 0.9f, szcVar.w));
                editTextBoldCursor.setTranslationX((1.0f - szcVar.w) * z00.d(80.0f, szcVar.getWidth(), 0));
                szcVar.invalidate();
                break;
            case 21:
                ((j0d) obj).y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                i0d i0dVar = (i0d) obj;
                i0dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i0dVar.c();
                break;
            case 23:
                v0d v0dVar = (v0d) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF3 = v0dVar.n;
                RectF rectF4 = v0dVar.o;
                if (!v0dVar.s) {
                    v0dVar.e();
                    float interpolation2 = v0dVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    w22 w22Var2 = v0dVar.a;
                    if (w22Var2 != null) {
                        w22Var2.V0(interpolation2);
                    } else {
                        v0dVar.c.setTranslationY(r8.getHeight() * interpolation2);
                    }
                    if (v0dVar.p != null && !rectF4.isEmpty()) {
                        eyc pendingDiamond = v0dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            i8c i8cVar = v0dVar.p;
                            TL_wallet.walletTransaction wallettransaction = v0dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = i8cVar.W;
                            if (wallettransaction2 != null && g8c.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF4.set(v0dVar.d(pendingDiamond));
                            }
                        }
                        float f6 = 1.0f - floatValue5;
                        float centerX3 = ((rectF4.centerX() - rectF3.centerX()) * 0.35f) + rectF3.centerX();
                        float min2 = Math.min(rectF3.centerY(), rectF4.centerY()) - ol.M(150.0f);
                        float f7 = f6 * f6;
                        float f8 = f6 * 2.0f * floatValue5;
                        float f9 = floatValue5 * floatValue5;
                        float centerX4 = (rectF4.centerX() * f9) + (centerX3 * f8) + (rectF3.centerX() * f7);
                        float centerY2 = (rectF4.centerY() * f9) + (f8 * min2) + (rectF3.centerY() * f7);
                        v0dVar.c(centerX4, centerY2, ((rectF4.width() - rectF3.width()) * floatValue5) + rectF3.width());
                        if (floatValue5 < 0.92f) {
                            v0dVar.j.g(centerX4, centerY2);
                        }
                        v0dVar.h.invalidate();
                        break;
                    }
                }
                break;
            case 24:
                t3d t3dVar = (t3d) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t3dVar.V = floatValue6;
                t3dVar.W.setAlpha(floatValue6);
                t3dVar.invalidate();
                break;
            default:
                iu iuVar = (iu) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iuVar.b0 = floatValue7;
                iuVar.j(floatValue7);
                iuVar.c0.setAlpha(iuVar.b0);
                iuVar.S.setTranslationX(ol.M(56.0f) * iuVar.b0);
                iuVar.P.setTranslationX(ol.M(112.0f) * iuVar.b0);
                iuVar.invalidate();
                break;
        }
    }
}
