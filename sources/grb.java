// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class grb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ grb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mrb mrbVar = (mrb) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mrbVar.H = floatValue;
                t1 t1Var = mrbVar.c;
                t1Var.setAlpha(floatValue);
                t1Var.setScaleX(cn.V1(0.9f, 1.0f, mrbVar.H));
                t1Var.setScaleY(cn.V1(0.9f, 1.0f, mrbVar.H));
                mrbVar.b.invalidate();
                break;
            case 1:
                yrb yrbVar = (yrb) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yrbVar.r = floatValue2;
                cxc cxcVar = yrbVar.y;
                if (cxcVar != null) {
                    cxcVar.a(Float.valueOf(Utilities.i(floatValue2, 1.0f, -1.0f)));
                }
                yrbVar.a.invalidate();
                break;
            case 2:
                ((ssb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                ((vsb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                jxb jxbVar = (jxb) obj;
                jxbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jxbVar.a.invalidate();
                break;
            case 5:
                r5c r5cVar = (r5c) obj;
                r5cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r5cVar.C.invalidate();
                break;
            case 6:
                u7c u7cVar = (u7c) obj;
                u7cVar.getClass();
                u7cVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u7cVar.getTextView().setAlpha(u7cVar.I);
                u7cVar.requestLayout();
                u7cVar.invalidate();
                break;
            case 7:
                y9c y9cVar = (y9c) obj;
                y9cVar.getClass();
                y9cVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y9cVar.C0.invalidate();
                y9cVar.H0.invalidate();
                y9cVar.W1.setAlpha(y9cVar.t1);
                y9cVar.V1.invalidate();
                y9cVar.f1();
                break;
            case 8:
                y9c y9cVar2 = ((n9c) obj).a;
                y9cVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y9cVar2.C0.invalidate();
                y9cVar2.H0.invalidate();
                y9cVar2.W1.setAlpha(y9cVar2.t1);
                y9cVar2.V1.invalidate();
                y9cVar2.f1();
                break;
            case 9:
                aac aacVar = (aac) ((hs3) ((jb) obj).b).b;
                aacVar.getTransitionParams().N1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aacVar.invalidate();
                break;
            case 10:
                jac jacVar = (jac) obj;
                jacVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jacVar.invalidate();
                break;
            case 11:
                qgc qgcVar = (qgc) obj;
                qgcVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = qgcVar.a.getChildCount();
                while (r2 < childCount) {
                    int U = RecyclerView.U(qgcVar.a.getChildAt(r2));
                    int i = qgcVar.d.e;
                    if (U < i || i <= 0) {
                        qgcVar.a.getChildAt(r2).setAlpha(1.0f);
                    } else {
                        qgcVar.a.getChildAt(r2).setAlpha(qgcVar.I);
                    }
                    r2++;
                }
                break;
            case 12:
                khc khcVar = (khc) obj;
                khcVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                khcVar.invalidate();
                break;
            case 13:
                gjc gjcVar = (gjc) obj;
                gjcVar.getClass();
                gjcVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 14:
                djc djcVar = (djc) obj;
                djcVar.m5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                djcVar.l0();
                break;
            case 15:
                ((ejc) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                ykc ykcVar = (ykc) obj;
                ykcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ykcVar.m();
                break;
            case 17:
                ((amc) obj).g(valueAnimator);
                break;
            case 18:
                lpc lpcVar = (lpc) obj;
                lpcVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lpcVar.invalidate();
                break;
            case 19:
                ((lrc) obj).D0(valueAnimator);
                break;
            case 20:
                ztc ztcVar = (ztc) obj;
                ztcVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ztcVar.f0 = valueAnimator.getAnimatedFraction();
                ztcVar.invalidate();
                break;
            case 21:
                hwc hwcVar = (hwc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hwcVar.b = floatValue3;
                hwcVar.setTranslationY(floatValue3);
                break;
            case 22:
                n4d n4dVar = (n4d) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n4dVar.setAnimationIdicatorProgress(floatValue4);
                m4d m4dVar = n4dVar.H;
                if (m4dVar != null) {
                    m4dVar.a(floatValue4);
                    break;
                }
                break;
            case 23:
                o5d o5dVar = (o5d) obj;
                o5dVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o5dVar.invalidate();
                break;
            case 24:
                h6d h6dVar = (h6d) obj;
                h6dVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6dVar.x();
                break;
            case 25:
                z6d z6dVar = (z6d) obj;
                z6dVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z6dVar.b.invalidate();
                break;
            case 26:
                ncd ncdVar = (ncd) obj;
                ncdVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ncdVar.invalidate();
                break;
            case 27:
                wcd wcdVar = (wcd) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wcdVar.c.setRotationY(floatValue5);
                boolean z = floatValue5 > 90.0f;
                wcdVar.d.setVisibility(z ? 4 : 0);
                wcdVar.e.setVisibility(z ? 0 : 4);
                break;
            case 28:
                sdd sddVar = (sdd) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qdd qddVar = sddVar.q;
                ded dedVar = sddVar.i;
                RectF rectF = sddVar.n;
                RectF rectF2 = sddVar.o;
                if (!sddVar.v) {
                    sddVar.e();
                    float interpolation = sddVar.k.getInterpolation(Math.min(1.0f, floatValue6 * 2.0f));
                    y42 y42Var = sddVar.c;
                    if (y42Var != null) {
                        y42Var.V0(interpolation);
                    } else {
                        sddVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (sddVar.p != null && !rectF2.isEmpty()) {
                        qk2 T6 = sddVar.e.T6(sddVar.f);
                        qk2 qk2Var = sddVar.p;
                        if (T6 != qk2Var) {
                            qk2Var.H0.q(false);
                            sddVar.p = T6;
                        } else {
                            T6 = qk2Var;
                        }
                        if (T6 != null && !sddVar.s) {
                            T6.H0.q(true);
                            bbd bbdVar = sddVar.p.H0.m;
                            if (bbdVar != null && bbdVar.isAttachedToWindow()) {
                                rectF2.set(sddVar.c(bbdVar));
                                sddVar.r = floatValue6;
                                float j = yw2.j(floatValue6, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = bxb.B(j, 2.0f, 3.0f, j * j);
                                dedVar.setAlpha((1.0f - B) * sddVar.l);
                                qddVar.setAlpha(B);
                                sddVar.d();
                                float f = 1.0f - floatValue6;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - cn.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue6;
                                float f4 = floatValue6 * floatValue6;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                sddVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue6) + rectF.width());
                                if (floatValue6 < 0.92f) {
                                    sddVar.j.g(centerX2, centerY);
                                }
                                sddVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                dedVar.setAlpha(0.0f);
                                qddVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            dedVar.setAlpha(0.0f);
                            qddVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            default:
                ded dedVar2 = (ded) obj;
                dedVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dedVar2.b();
                break;
        }
    }
}
