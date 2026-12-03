// default package

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cja implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cja(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        hza hzaVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zv3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                toa toaVar = (toa) obj;
                toaVar.T0(toaVar.getTabProgress());
                break;
            case 2:
                ((nna) obj).h.invalidate();
                break;
            case 3:
                xoa xoaVar = (xoa) obj;
                xoaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xoaVar.invalidate();
                break;
            case 4:
                lra lraVar = (lra) obj;
                lraVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lraVar.invalidate();
                break;
            case 5:
                tsa tsaVar = (tsa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tsaVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (wtb.I.o()) {
                    ol.h(colorMatrix, (1.0f - tsaVar.w) * (-0.3f));
                }
                tsaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 6:
                p0b p0bVar = (p0b) obj;
                p0bVar.S2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p0bVar.J1();
                break;
            case 7:
                ((oza) obj).h.invalidate();
                break;
            case 8:
                iza izaVar = (iza) obj;
                izaVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                izaVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (hzaVar = izaVar.I) != null && (z = hzaVar.l) && z) {
                    hzaVar.l = false;
                    hzaVar.b();
                }
                izaVar.invalidate();
                break;
            case 9:
                ((w0b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 10:
                d1b d1bVar = (d1b) obj;
                d1bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d1bVar.invalidate();
                break;
            case 11:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi2 gi2Var = ((t4b) obj).c;
                gi2Var.setScaleX(floatValue3);
                gi2Var.setScaleY(floatValue3);
                break;
            case 12:
                s5b s5bVar = (s5b) obj;
                s5bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s5bVar.invalidate();
                break;
            case 13:
                y6b y6bVar = (y6b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y6bVar.e.setAlpha(1.0f - floatValue4);
                mg0 mg0Var = y6bVar.b;
                mg0Var.A0.f = floatValue4;
                y6bVar.c.invalidate();
                mg0Var.invalidate();
                break;
            case 14:
                ((m8b) obj).K1(valueAnimator);
                break;
            case 15:
                s8b s8bVar = (s8b) obj;
                s8bVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s8bVar.a();
                break;
            case 16:
                e9b e9bVar = (e9b) obj;
                e9bVar.getClass();
                e9bVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 17:
                vab vabVar = (vab) obj;
                vabVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vabVar.invalidate();
                break;
            case 18:
                bk9 bk9Var = (bk9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) bk9Var.d;
                zbb zbbVar = (zbb) arrayList.get(bk9Var.c);
                zbbVar.n = floatValue5;
                zbbVar.invalidate();
                int i = bk9Var.b;
                if (i != -1) {
                    zbb zbbVar2 = (zbb) arrayList.get(i);
                    zbbVar2.n = 1.0f - floatValue5;
                    zbbVar2.invalidate();
                    break;
                }
                break;
            case 19:
                zcb zcbVar = (zcb) obj;
                zcbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zcbVar.invalidate();
                zcbVar.requestLayout();
                zcbVar.L.requestLayout();
                break;
            case 20:
                eeb eebVar = (eeb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eebVar.E = floatValue6;
                u1 u1Var = eebVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(ol.S1(0.9f, 1.0f, eebVar.E));
                u1Var.setScaleY(ol.S1(0.9f, 1.0f, eebVar.E));
                eebVar.b.invalidate();
                break;
            case 21:
                reb rebVar = (reb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rebVar.r = floatValue7;
                pic picVar = rebVar.y;
                if (picVar != null) {
                    picVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                rebVar.a.invalidate();
                break;
            case 22:
                ((mfb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 23:
                ((ofb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 24:
                ckb ckbVar = (ckb) obj;
                ckbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ckbVar.a.invalidate();
                break;
            case 25:
                ksb ksbVar = (ksb) obj;
                ksbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ksbVar.C.invalidate();
                break;
            case 26:
                mwb mwbVar = (mwb) obj;
                mwbVar.getClass();
                mwbVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.z0.invalidate();
                mwbVar.E0.invalidate();
                mwbVar.T1.setAlpha(mwbVar.q1);
                mwbVar.S1.invalidate();
                mwbVar.X0();
                break;
            case 27:
                mwb mwbVar2 = ((bwb) obj).a;
                mwbVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar2.z0.invalidate();
                mwbVar2.E0.invalidate();
                mwbVar2.T1.setAlpha(mwbVar2.q1);
                mwbVar2.S1.invalidate();
                mwbVar2.X0();
                break;
            case 28:
                owb owbVar = (owb) ((vn3) ((gb) obj).b).b;
                owbVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                owbVar.invalidate();
                break;
            default:
                wwb wwbVar = (wwb) obj;
                wwbVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wwbVar.invalidate();
                break;
        }
    }
}
