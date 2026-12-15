// default package

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eaa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eaa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        k3b k3bVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jaa jaaVar = (jaa) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jaaVar.M = floatValue;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = jaaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue);
                syb sybVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(jaaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(jaaVar.M, i, itemsCount, 4.0f);
                    sybVar.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    sybVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 1:
                ((aca) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                qca qcaVar = (qca) obj;
                qcaVar.r = ((Float) qcaVar.x.getAnimatedValue()).floatValue();
                qcaVar.invalidate();
                break;
            case 3:
                fda fdaVar = (fda) obj;
                fdaVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fdaVar.e.setTranslationY(((-fdaVar.d) + fdaVar.getMeasuredHeight()) - fdaVar.w);
                break;
            case 4:
                dha dhaVar = (dha) obj;
                dhaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dhaVar.invalidate();
                break;
            case 5:
                ((ala) obj).m0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 6:
                xma xmaVar = (xma) obj;
                una unaVar = xmaVar.b;
                unaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                unaVar.i1.invalidate();
                xmaVar.invalidate();
                break;
            case 7:
                ((yw3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                rsa rsaVar = (rsa) obj;
                rsaVar.X0(rsaVar.getTabProgress());
                break;
            case 9:
                ((lra) obj).h.invalidate();
                break;
            case 10:
                usa usaVar = (usa) obj;
                usaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                usaVar.invalidate();
                break;
            case 11:
                nva nvaVar = (nva) obj;
                nvaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvaVar.invalidate();
                break;
            case 12:
                swa swaVar = (swa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                swaVar.w = floatValue2;
                colorMatrix.setSaturation(floatValue2);
                if (eyb.I.o()) {
                    bm.h(colorMatrix, (1.0f - swaVar.w) * (-0.3f));
                }
                swaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 13:
                t4b t4bVar = (t4b) obj;
                t4bVar.W2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t4bVar.L1();
                break;
            case 14:
                ((r3b) obj).h.invalidate();
                break;
            case 15:
                l3b l3bVar = (l3b) obj;
                l3bVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l3bVar.F = floatValue3;
                if (floatValue3 >= 0.8f && (k3bVar = l3bVar.I) != null && (z = k3bVar.l) && z) {
                    k3bVar.l = false;
                    k3bVar.b();
                }
                l3bVar.invalidate();
                break;
            case 16:
                ((a5b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 17:
                h5b h5bVar = (h5b) obj;
                h5bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h5bVar.invalidate();
                break;
            case 18:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bj2 bj2Var = ((x8b) obj).c;
                bj2Var.setScaleX(floatValue4);
                bj2Var.setScaleY(floatValue4);
                break;
            case 19:
                y9b y9bVar = (y9b) obj;
                y9bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y9bVar.invalidate();
                break;
            case 20:
                dbb dbbVar = (dbb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dbbVar.e.setAlpha(1.0f - floatValue5);
                xg0 xg0Var = dbbVar.b;
                xg0Var.A0.f = floatValue5;
                dbbVar.c.invalidate();
                xg0Var.invalidate();
                break;
            case 21:
                ((rcb) obj).K1(valueAnimator);
                break;
            case 22:
                xcb xcbVar = (xcb) obj;
                xcbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xcbVar.a();
                break;
            case 23:
                jdb jdbVar = (jdb) obj;
                jdbVar.getClass();
                jdbVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 24:
                bfb bfbVar = (bfb) obj;
                bfbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bfbVar.invalidate();
                break;
            case 25:
                nn9 nn9Var = (nn9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) nn9Var.d;
                fgb fgbVar = (fgb) arrayList.get(nn9Var.c);
                fgbVar.n = floatValue6;
                fgbVar.invalidate();
                int i2 = nn9Var.b;
                if (i2 != -1) {
                    fgb fgbVar2 = (fgb) arrayList.get(i2);
                    fgbVar2.n = 1.0f - floatValue6;
                    fgbVar2.invalidate();
                    break;
                }
                break;
            case 26:
                ehb ehbVar = (ehb) obj;
                ehbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ehbVar.invalidate();
                ehbVar.requestLayout();
                ehbVar.L.requestLayout();
                break;
            case 27:
                pib pibVar = (pib) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pibVar.E = floatValue7;
                u1 u1Var = pibVar.c;
                u1Var.setAlpha(floatValue7);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, pibVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, pibVar.E));
                pibVar.b.invalidate();
                break;
            case 28:
                bjb bjbVar = (bjb) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bjbVar.r = floatValue8;
                zmc zmcVar = bjbVar.y;
                if (zmcVar != null) {
                    zmcVar.a(Float.valueOf(Utilities.i(floatValue8, 1.0f, -1.0f)));
                }
                bjbVar.a.invalidate();
                break;
            default:
                ((vjb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
