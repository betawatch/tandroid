// default package

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fga implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fga(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ycb ycbVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                iga igaVar = (iga) obj;
                igaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (igaVar.W) {
                    igaVar.R.invalidate();
                    break;
                }
                break;
            case 1:
                ((gia) obj).e.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                hia hiaVar = (hia) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hiaVar.r = floatValue;
                View view = hiaVar.e;
                if (view != null) {
                    view.setAlpha(floatValue);
                    break;
                } else {
                    lp3 lp3Var = hiaVar.d;
                    if (lp3Var != null) {
                        lp3Var.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                lja ljaVar = (lja) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ljaVar.P = floatValue2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ljaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue2);
                csd csdVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(d93.g.getInterpolation(ljaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = an.s(ljaVar.P, i, itemsCount, 4.0f);
                    csdVar.getChildAt(i).setTranslationY((1.0f - s) * an.M(-12.0f));
                    csdVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 4:
                ((gla) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                wla wlaVar = (wla) obj;
                wlaVar.r = ((Float) wlaVar.x.getAnimatedValue()).floatValue();
                wlaVar.invalidate();
                break;
            case 6:
                lma lmaVar = (lma) obj;
                lmaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmaVar.e.setTranslationY(((-lmaVar.d) + lmaVar.getMeasuredHeight()) - lmaVar.w);
                break;
            case 7:
                iqa iqaVar = (iqa) obj;
                iqaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iqaVar.invalidate();
                break;
            case 8:
                ((jua) obj).t0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                fwa fwaVar = (fwa) obj;
                bxa bxaVar = fwaVar.b;
                bxaVar.o2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bxaVar.l1.invalidate();
                fwaVar.invalidate();
                break;
            case 10:
                ((o04) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                s1b s1bVar = (s1b) obj;
                s1bVar.Z0(s1bVar.getTabProgress());
                break;
            case 12:
                ((o0b) obj).h.invalidate();
                break;
            case 13:
                v1b v1bVar = (v1b) obj;
                v1bVar.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v1bVar.invalidate();
                break;
            case 14:
                y4b y4bVar = (y4b) obj;
                y4bVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4bVar.invalidate();
                break;
            case 15:
                g6b g6bVar = (g6b) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g6bVar.w = floatValue3;
                colorMatrix.setSaturation(floatValue3);
                if (ord.I.o()) {
                    an.h(colorMatrix, (1.0f - g6bVar.w) * (-0.3f));
                }
                g6bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 16:
                geb gebVar = (geb) obj;
                gebVar.c3.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gebVar.O1();
                break;
            case 17:
                ((fdb) obj).h.invalidate();
                break;
            case 18:
                zcb zcbVar = (zcb) obj;
                zcbVar.getClass();
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zcbVar.I = floatValue4;
                if (floatValue4 >= 0.8f && (ycbVar = zcbVar.L) != null && (z = ycbVar.l) && z) {
                    ycbVar.l = false;
                    ycbVar.b();
                }
                zcbVar.invalidate();
                break;
            case 19:
                ((neb) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 20:
                ueb uebVar = (ueb) obj;
                uebVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uebVar.invalidate();
                break;
            case 21:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk2 yk2Var = ((kib) obj).c;
                yk2Var.setScaleX(floatValue5);
                yk2Var.setScaleY(floatValue5);
                break;
            case 22:
                kjb kjbVar = (kjb) obj;
                kjbVar.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kjbVar.invalidate();
                break;
            case 23:
                pkb pkbVar = (pkb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pkbVar.e.setAlpha(1.0f - floatValue6);
                gi0 gi0Var = pkbVar.b;
                gi0Var.D0.f = floatValue6;
                pkbVar.c.invalidate();
                gi0Var.invalidate();
                break;
            case 24:
                ((bmb) obj).M1(valueAnimator);
                break;
            case 25:
                hmb hmbVar = (hmb) obj;
                hmbVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hmbVar.a();
                break;
            case 26:
                umb umbVar = (umb) obj;
                umbVar.getClass();
                umbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 27:
                lob lobVar = (lob) obj;
                lobVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lobVar.invalidate();
                break;
            case 28:
                zv9 zv9Var = (zv9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) zv9Var.d;
                qpb qpbVar = (qpb) arrayList.get(zv9Var.c);
                qpbVar.n = floatValue7;
                qpbVar.invalidate();
                int i2 = zv9Var.b;
                if (i2 != -1) {
                    qpb qpbVar2 = (qpb) arrayList.get(i2);
                    qpbVar2.n = 1.0f - floatValue7;
                    qpbVar2.invalidate();
                    break;
                }
                break;
            default:
                pqb pqbVar = (pqb) obj;
                pqbVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pqbVar.invalidate();
                pqbVar.requestLayout();
                pqbVar.O.requestLayout();
                break;
        }
    }
}
