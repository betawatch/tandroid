// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                ((prb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ((rrb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                nwb nwbVar = (nwb) obj;
                nwbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nwbVar.a.invalidate();
                break;
            case 3:
                w4c w4cVar = (w4c) obj;
                w4cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w4cVar.C.invalidate();
                break;
            case 4:
                b7c b7cVar = (b7c) obj;
                b7cVar.getClass();
                b7cVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b7cVar.getTextView().setAlpha(b7cVar.I);
                b7cVar.requestLayout();
                b7cVar.invalidate();
                break;
            case 5:
                f9c f9cVar = (f9c) obj;
                f9cVar.getClass();
                f9cVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9cVar.C0.invalidate();
                f9cVar.H0.invalidate();
                f9cVar.W1.setAlpha(f9cVar.t1);
                f9cVar.V1.invalidate();
                f9cVar.f1();
                break;
            case 6:
                f9c f9cVar2 = ((u8c) obj).a;
                f9cVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9cVar2.C0.invalidate();
                f9cVar2.H0.invalidate();
                f9cVar2.W1.setAlpha(f9cVar2.t1);
                f9cVar2.V1.invalidate();
                f9cVar2.f1();
                break;
            case 7:
                h9c h9cVar = (h9c) ((fr3) ((jb) obj).b).b;
                h9cVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h9cVar.invalidate();
                break;
            case 8:
                q9c q9cVar = (q9c) obj;
                q9cVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q9cVar.invalidate();
                break;
            case 9:
                ufc ufcVar = (ufc) obj;
                ufcVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = ufcVar.a.getChildCount();
                while (r3 < childCount) {
                    int U = RecyclerView.U(ufcVar.a.getChildAt(r3));
                    int i = ufcVar.d.e;
                    if (U < i || i <= 0) {
                        ufcVar.a.getChildAt(r3).setAlpha(1.0f);
                    } else {
                        ufcVar.a.getChildAt(r3).setAlpha(ufcVar.I);
                    }
                    r3++;
                }
                break;
            case 10:
                ogc ogcVar = (ogc) obj;
                ogcVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ogcVar.invalidate();
                break;
            case 11:
                lic licVar = (lic) obj;
                licVar.getClass();
                licVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                iic iicVar = (iic) obj;
                iicVar.m5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iicVar.m0();
                break;
            case 13:
                ((jic) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 14:
                ekc ekcVar = (ekc) obj;
                ekcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ekcVar.m();
                break;
            case 15:
                ((elc) obj).g(valueAnimator);
                break;
            case 16:
                poc pocVar = (poc) obj;
                pocVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pocVar.invalidate();
                break;
            case 17:
                ((mqc) obj).D0(valueAnimator);
                break;
            case 18:
                atc atcVar = (atc) obj;
                atcVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                atcVar.f0 = valueAnimator.getAnimatedFraction();
                atcVar.invalidate();
                break;
            case 19:
                cvc cvcVar = (cvc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cvcVar.b = floatValue;
                cvcVar.setTranslationY(floatValue);
                break;
            case 20:
                o3d o3dVar = (o3d) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o3dVar.setAnimationIdicatorProgress(floatValue2);
                n3d n3dVar = o3dVar.H;
                if (n3dVar != null) {
                    n3dVar.a(floatValue2);
                    break;
                }
                break;
            case 21:
                q4d q4dVar = (q4d) obj;
                q4dVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q4dVar.invalidate();
                break;
            case 22:
                i5d i5dVar = (i5d) obj;
                i5dVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5dVar.x();
                break;
            case 23:
                a6d a6dVar = (a6d) obj;
                a6dVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a6dVar.b.invalidate();
                break;
            case 24:
                lbd lbdVar = (lbd) obj;
                lbdVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lbdVar.invalidate();
                break;
            case 25:
                tbd tbdVar = (tbd) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tbdVar.c.setRotationY(floatValue3);
                boolean z = floatValue3 > 90.0f;
                tbdVar.d.setVisibility(z ? 4 : 0);
                tbdVar.e.setVisibility(z ? 0 : 4);
                break;
            case 26:
                pcd pcdVar = (pcd) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ncd ncdVar = pcdVar.q;
                add addVar = pcdVar.i;
                RectF rectF = pcdVar.n;
                RectF rectF2 = pcdVar.o;
                if (!pcdVar.v) {
                    pcdVar.e();
                    float interpolation = pcdVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    d42 d42Var = pcdVar.c;
                    if (d42Var != null) {
                        d42Var.V0(interpolation);
                    } else {
                        pcdVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (pcdVar.p != null && !rectF2.isEmpty()) {
                        oj2 S6 = pcdVar.e.S6(pcdVar.f);
                        oj2 oj2Var = pcdVar.p;
                        if (S6 != oj2Var) {
                            oj2Var.H0.q(false);
                            pcdVar.p = S6;
                        } else {
                            S6 = oj2Var;
                        }
                        if (S6 != null && !pcdVar.s) {
                            S6.H0.q(true);
                            z9d z9dVar = pcdVar.p.H0.m;
                            if (z9dVar != null && z9dVar.isAttachedToWindow()) {
                                rectF2.set(pcdVar.c(z9dVar));
                                pcdVar.r = floatValue4;
                                float j = xv2.j(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = cyb.B(j, 2.0f, 3.0f, j * j);
                                addVar.setAlpha((1.0f - B) * pcdVar.l);
                                ncdVar.setAlpha(B);
                                pcdVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - cm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                pcdVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    pcdVar.j.g(centerX2, centerY);
                                }
                                pcdVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                addVar.setAlpha(0.0f);
                                ncdVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            addVar.setAlpha(0.0f);
                            ncdVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            case 27:
                add addVar2 = (add) obj;
                addVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                addVar2.b();
                break;
            case 28:
                ((mdd) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                med medVar = (med) obj;
                medVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                medVar.invalidate();
                break;
        }
    }
}
