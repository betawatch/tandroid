// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fbb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fbb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kbb kbbVar = (kbb) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kbbVar.H = floatValue;
                t1 t1Var = kbbVar.c;
                t1Var.setAlpha(floatValue);
                t1Var.setScaleX(pm.V1(0.9f, 1.0f, kbbVar.H));
                t1Var.setScaleY(pm.V1(0.9f, 1.0f, kbbVar.H));
                kbbVar.b.invalidate();
                break;
            case 1:
                wbb wbbVar = (wbb) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wbbVar.r = floatValue2;
                yjf yjfVar = wbbVar.y;
                if (yjfVar != null) {
                    yjfVar.a(Float.valueOf(Utilities.i(floatValue2, 1.0f, -1.0f)));
                }
                wbbVar.a.invalidate();
                break;
            case 2:
                ((ncb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                ((qcb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                jhb jhbVar = (jhb) obj;
                jhbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jhbVar.a.invalidate();
                break;
            case 5:
                mte mteVar = (mte) obj;
                mteVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mteVar.C.invalidate();
                break;
            case 6:
                qve qveVar = (qve) obj;
                qveVar.getClass();
                qveVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qveVar.getTextView().setAlpha(qveVar.I);
                qveVar.requestLayout();
                qveVar.invalidate();
                break;
            case 7:
                kxe kxeVar = (kxe) obj;
                kxeVar.getClass();
                kxeVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kxeVar.C0.invalidate();
                kxeVar.H0.invalidate();
                kxeVar.W1.setAlpha(kxeVar.t1);
                kxeVar.V1.invalidate();
                kxeVar.f1();
                break;
            case 8:
                kxe kxeVar2 = (kxe) ((po8) obj).b;
                kxeVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kxeVar2.C0.invalidate();
                kxeVar2.H0.invalidate();
                kxeVar2.W1.setAlpha(kxeVar2.t1);
                kxeVar2.V1.invalidate();
                kxeVar2.f1();
                break;
            case 9:
                mxe mxeVar = (mxe) ((nn3) ((jb) obj).b).b;
                mxeVar.getTransitionParams().N1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mxeVar.invalidate();
                break;
            case 10:
                vxe vxeVar = (vxe) obj;
                vxeVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vxeVar.invalidate();
                break;
            case 11:
                a4f a4fVar = (a4f) obj;
                a4fVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = a4fVar.a.getChildCount();
                while (r2 < childCount) {
                    int U = RecyclerView.U(a4fVar.a.getChildAt(r2));
                    int i = a4fVar.d.e;
                    if (U < i || i <= 0) {
                        a4fVar.a.getChildAt(r2).setAlpha(1.0f);
                    } else {
                        a4fVar.a.getChildAt(r2).setAlpha(a4fVar.I);
                    }
                    r2++;
                }
                break;
            case 12:
                w4f w4fVar = (w4f) obj;
                w4fVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w4fVar.invalidate();
                break;
            case 13:
                l6f l6fVar = (l6f) obj;
                l6fVar.getClass();
                l6fVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 14:
                j6f j6fVar = (j6f) obj;
                j6fVar.n5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j6fVar.m0();
                break;
            case 15:
                ((c6f) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                z7f z7fVar = (z7f) obj;
                z7fVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z7fVar.m();
                break;
            case 17:
                ((b9f) obj).g(valueAnimator);
                break;
            case 18:
                ucf ucfVar = (ucf) obj;
                ucfVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ucfVar.invalidate();
                break;
            case 19:
                ((nef) obj).C0(valueAnimator);
                break;
            case 20:
                ygf ygfVar = (ygf) obj;
                ygfVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ygfVar.f0 = valueAnimator.getAnimatedFraction();
                ygfVar.invalidate();
                break;
            case 21:
                djf djfVar = (djf) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                djfVar.b = floatValue3;
                djfVar.setTranslationY(floatValue3);
                break;
            case 22:
                trf trfVar = (trf) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                trfVar.setAnimationIdicatorProgress(floatValue4);
                srf srfVar = trfVar.H;
                if (srfVar != null) {
                    srfVar.a(floatValue4);
                    break;
                }
                break;
            case 23:
                wsf wsfVar = (wsf) obj;
                wsfVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wsfVar.invalidate();
                break;
            case 24:
                mtf mtfVar = (mtf) obj;
                mtfVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mtfVar.x();
                break;
            case 25:
                duf dufVar = (duf) obj;
                dufVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dufVar.b.invalidate();
                break;
            case 26:
                lzf lzfVar = (lzf) obj;
                lzfVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lzfVar.invalidate();
                break;
            case 27:
                uzf uzfVar = (uzf) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uzfVar.c.setRotationY(floatValue5);
                boolean z = floatValue5 > 90.0f;
                uzfVar.d.setVisibility(z ? 4 : 0);
                uzfVar.e.setVisibility(z ? 0 : 4);
                break;
            case 28:
                q0g q0gVar = (q0g) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o0g o0gVar = q0gVar.q;
                b1g b1gVar = q0gVar.i;
                RectF rectF = q0gVar.n;
                RectF rectF2 = q0gVar.o;
                if (!q0gVar.v) {
                    q0gVar.e();
                    float interpolation = q0gVar.k.getInterpolation(Math.min(1.0f, floatValue6 * 2.0f));
                    s12 s12Var = q0gVar.c;
                    if (s12Var != null) {
                        s12Var.V0(interpolation);
                    } else {
                        q0gVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (q0gVar.p != null && !rectF2.isEmpty()) {
                        kg2 W6 = q0gVar.e.W6(q0gVar.f);
                        kg2 kg2Var = q0gVar.p;
                        if (W6 != kg2Var) {
                            kg2Var.H0.q(false);
                            q0gVar.p = W6;
                        } else {
                            W6 = kg2Var;
                        }
                        if (W6 != null && !q0gVar.s) {
                            W6.H0.q(true);
                            cyf cyfVar = q0gVar.p.H0.m;
                            if (cyfVar != null && cyfVar.isAttachedToWindow()) {
                                rectF2.set(q0gVar.c(cyfVar));
                                q0gVar.r = floatValue6;
                                float j = os2.j(floatValue6, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = loa.B(j, 2.0f, 3.0f, j * j);
                                b1gVar.setAlpha((1.0f - B) * q0gVar.l);
                                o0gVar.setAlpha(B);
                                q0gVar.d();
                                float f = 1.0f - floatValue6;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - pm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue6;
                                float f4 = floatValue6 * floatValue6;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                q0gVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue6) + rectF.width());
                                if (floatValue6 < 0.92f) {
                                    q0gVar.j.g(centerX2, centerY);
                                }
                                q0gVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                b1gVar.setAlpha(0.0f);
                                o0gVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            b1gVar.setAlpha(0.0f);
                            o0gVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            default:
                b1g b1gVar2 = (b1g) obj;
                b1gVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b1gVar2.b();
                break;
        }
    }
}
