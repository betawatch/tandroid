// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dxb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dxb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jyb jybVar = (jyb) obj;
                jybVar.getClass();
                jybVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jybVar.z0.invalidate();
                jybVar.E0.invalidate();
                jybVar.T1.setAlpha(jybVar.q1);
                jybVar.S1.invalidate();
                jybVar.X0();
                break;
            case 1:
                jyb jybVar2 = ((yxb) obj).a;
                jybVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jybVar2.z0.invalidate();
                jybVar2.E0.invalidate();
                jybVar2.T1.setAlpha(jybVar2.q1);
                jybVar2.S1.invalidate();
                jybVar2.X0();
                break;
            case 2:
                lyb lybVar = (lyb) ((bo3) ((ib) obj).b).b;
                lybVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lybVar.invalidate();
                break;
            case 3:
                uyb uybVar = (uyb) obj;
                uybVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uybVar.invalidate();
                break;
            case 4:
                v4c v4cVar = (v4c) obj;
                v4cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = v4cVar.a.getChildCount();
                while (r6 < childCount) {
                    int S = RecyclerView.S(v4cVar.a.getChildAt(r6));
                    int i = v4cVar.d.e;
                    if (S < i || i <= 0) {
                        v4cVar.a.getChildAt(r6).setAlpha(1.0f);
                    } else {
                        v4cVar.a.getChildAt(r6).setAlpha(v4cVar.F);
                    }
                    r6++;
                }
                break;
            case 5:
                p5c p5cVar = (p5c) obj;
                p5cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p5cVar.invalidate();
                break;
            case 6:
                l7c l7cVar = (l7c) obj;
                l7cVar.getClass();
                l7cVar.W0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                i7c i7cVar = (i7c) obj;
                i7cVar.j5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i7cVar.n0();
                break;
            case 8:
                ((j7c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                d9c d9cVar = (d9c) obj;
                d9cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d9cVar.m();
                break;
            case 10:
                ((dac) obj).g(valueAnimator);
                break;
            case 11:
                gdc gdcVar = (gdc) obj;
                gdcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gdcVar.invalidate();
                break;
            case 12:
                uhc uhcVar = (uhc) obj;
                uhcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uhcVar.c0 = valueAnimator.getAnimatedFraction();
                uhcVar.invalidate();
                break;
            case 13:
                sjc sjcVar = (sjc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sjcVar.b = floatValue;
                sjcVar.setTranslationY(floatValue);
                break;
            case 14:
                sqc sqcVar = (sqc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sqcVar.setAnimationIdicatorProgress(floatValue2);
                rqc rqcVar = sqcVar.E;
                if (rqcVar != null) {
                    rqcVar.a(floatValue2);
                    break;
                }
                break;
            case 15:
                urc urcVar = (urc) obj;
                urcVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urcVar.invalidate();
                break;
            case 16:
                msc mscVar = (msc) obj;
                mscVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.x();
                break;
            case 17:
                dtc dtcVar = (dtc) obj;
                dtcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dtcVar.b.invalidate();
                break;
            case 18:
                myc mycVar = (myc) obj;
                mycVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mycVar.invalidate();
                break;
            case 19:
                uyc uycVar = (uyc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uycVar.c.setRotationY(floatValue3);
                boolean z = floatValue3 > 90.0f;
                uycVar.d.setVisibility(z ? 4 : 0);
                uycVar.e.setVisibility(z ? 0 : 4);
                break;
            case 20:
                rzc rzcVar = (rzc) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pzc pzcVar = rzcVar.q;
                c0d c0dVar = rzcVar.i;
                RectF rectF = rzcVar.n;
                RectF rectF2 = rzcVar.o;
                if (!rzcVar.v) {
                    rzcVar.e();
                    float interpolation = rzcVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    b32 b32Var = rzcVar.c;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        rzcVar.b.setTranslationY(r12.getHeight() * interpolation);
                    }
                    if (rzcVar.p != null && !rectF2.isEmpty()) {
                        km1 M6 = rzcVar.e.M6(rzcVar.f);
                        km1 km1Var = rzcVar.p;
                        if (M6 != km1Var) {
                            km1Var.I0.i(false);
                            rzcVar.p = M6;
                        } else {
                            M6 = km1Var;
                        }
                        if (M6 != null && !rzcVar.s) {
                            M6.I0.i(true);
                            zwc zwcVar = rzcVar.p.I0.m;
                            if (zwcVar != null && zwcVar.isAttachedToWindow()) {
                                rectF2.set(rzcVar.c(zwcVar));
                                rzcVar.r = floatValue4;
                                float h = gu2.h(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = pvb.B(h, 2.0f, 3.0f, h * h);
                                c0dVar.setAlpha((1.0f - B) * rzcVar.l);
                                pzcVar.setAlpha(B);
                                rzcVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - ul.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                rzcVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    rzcVar.j.g(centerX2, centerY);
                                }
                                rzcVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                c0dVar.setAlpha(0.0f);
                                pzcVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            c0dVar.setAlpha(0.0f);
                            pzcVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            case 21:
                c0d c0dVar2 = (c0d) obj;
                c0dVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c0dVar2.b();
                break;
            case 22:
                ((o0d) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 23:
                m1d m1dVar = (m1d) obj;
                m1dVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m1dVar.invalidate();
                break;
            case 24:
                o1d o1dVar = (o1d) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                o1dVar.w = f5.floatValue();
                o1dVar.f.a(f5);
                View view = o1dVar.a;
                view.setAlpha(1.0f - o1d.c(0.05f, 0.45f, o1dVar.w));
                view.setScaleX(1.0f - (o1dVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = o1dVar.b;
                editTextBoldCursor.setAlpha(o1d.c(0.3f, 0.9f, o1dVar.w));
                editTextBoldCursor.setTranslationX((1.0f - o1dVar.w) * f10.d(80.0f, o1dVar.getWidth(), 0));
                o1dVar.invalidate();
                break;
            case 25:
                ((e2d) obj).y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 26:
                d2d d2dVar = (d2d) obj;
                d2dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d2dVar.c();
                break;
            case 27:
                q2d q2dVar = (q2d) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF3 = q2dVar.n;
                RectF rectF4 = q2dVar.o;
                if (!q2dVar.s) {
                    q2dVar.e();
                    float interpolation2 = q2dVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    b32 b32Var2 = q2dVar.a;
                    if (b32Var2 != null) {
                        b32Var2.V0(interpolation2);
                    } else {
                        q2dVar.c.setTranslationY(r8.getHeight() * interpolation2);
                    }
                    if (q2dVar.p != null && !rectF4.isEmpty()) {
                        c0d pendingDiamond = q2dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            dac dacVar = q2dVar.p;
                            TL_wallet.walletTransaction wallettransaction = q2dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = dacVar.W;
                            if (wallettransaction2 != null && bac.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF4.set(q2dVar.d(pendingDiamond));
                            }
                        }
                        float f6 = 1.0f - floatValue5;
                        float centerX3 = ((rectF4.centerX() - rectF3.centerX()) * 0.35f) + rectF3.centerX();
                        float min2 = Math.min(rectF3.centerY(), rectF4.centerY()) - ul.M(150.0f);
                        float f7 = f6 * f6;
                        float f8 = f6 * 2.0f * floatValue5;
                        float f9 = floatValue5 * floatValue5;
                        float centerX4 = (rectF4.centerX() * f9) + (centerX3 * f8) + (rectF3.centerX() * f7);
                        float centerY2 = (rectF4.centerY() * f9) + (f8 * min2) + (rectF3.centerY() * f7);
                        q2dVar.c(centerX4, centerY2, ((rectF4.width() - rectF3.width()) * floatValue5) + rectF3.width());
                        if (floatValue5 < 0.92f) {
                            q2dVar.j.g(centerX4, centerY2);
                        }
                        q2dVar.h.invalidate();
                        break;
                    }
                }
                break;
            case 28:
                r5d r5dVar = (r5d) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r5dVar.V = floatValue6;
                r5dVar.W.setAlpha(floatValue6);
                r5dVar.invalidate();
                break;
            default:
                ou ouVar = (ou) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ouVar.b0 = floatValue7;
                ouVar.j(floatValue7);
                ouVar.c0.setAlpha(ouVar.b0);
                ouVar.S.setTranslationX(ul.M(56.0f) * ouVar.b0);
                ouVar.P.setTranslationX(ul.M(112.0f) * ouVar.b0);
                ouVar.invalidate();
                break;
        }
    }
}
