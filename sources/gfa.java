// default package

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gfa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gfa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        zbb zbbVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jfa jfaVar = (jfa) obj;
                jfaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (jfaVar.W) {
                    jfaVar.R.invalidate();
                    break;
                }
                break;
            case 1:
                ((gha) obj).e.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                hha hhaVar = (hha) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hhaVar.r = floatValue;
                View view = hhaVar.e;
                if (view != null) {
                    view.setAlpha(floatValue);
                    break;
                } else {
                    kp3 kp3Var = hhaVar.d;
                    if (kp3Var != null) {
                        kp3Var.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                lia liaVar = (lia) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                liaVar.P = floatValue2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = liaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue2);
                tqd tqdVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(c93.g.getInterpolation(liaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = an.s(liaVar.P, i, itemsCount, 4.0f);
                    tqdVar.getChildAt(i).setTranslationY((1.0f - s) * an.M(-12.0f));
                    tqdVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 4:
                ((gka) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                wka wkaVar = (wka) obj;
                wkaVar.r = ((Float) wkaVar.x.getAnimatedValue()).floatValue();
                wkaVar.invalidate();
                break;
            case 6:
                lla llaVar = (lla) obj;
                llaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                llaVar.e.setTranslationY(((-llaVar.d) + llaVar.getMeasuredHeight()) - llaVar.w);
                break;
            case 7:
                jpa jpaVar = (jpa) obj;
                jpaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jpaVar.invalidate();
                break;
            case 8:
                ((jta) obj).t0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                fva fvaVar = (fva) obj;
                bwa bwaVar = fvaVar.b;
                bwaVar.o2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bwaVar.l1.invalidate();
                fvaVar.invalidate();
                break;
            case 10:
                ((n04) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                t0b t0bVar = (t0b) obj;
                t0bVar.Z0(t0bVar.getTabProgress());
                break;
            case 12:
                ((pza) obj).h.invalidate();
                break;
            case 13:
                w0b w0bVar = (w0b) obj;
                w0bVar.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w0bVar.invalidate();
                break;
            case 14:
                z3b z3bVar = (z3b) obj;
                z3bVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z3bVar.invalidate();
                break;
            case 15:
                h5b h5bVar = (h5b) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h5bVar.w = floatValue3;
                colorMatrix.setSaturation(floatValue3);
                if (fqd.I.o()) {
                    an.h(colorMatrix, (1.0f - h5bVar.w) * (-0.3f));
                }
                h5bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 16:
                hdb hdbVar = (hdb) obj;
                hdbVar.c3.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hdbVar.O1();
                break;
            case 17:
                ((gcb) obj).h.invalidate();
                break;
            case 18:
                acb acbVar = (acb) obj;
                acbVar.getClass();
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                acbVar.I = floatValue4;
                if (floatValue4 >= 0.8f && (zbbVar = acbVar.L) != null && (z = zbbVar.l) && z) {
                    zbbVar.l = false;
                    zbbVar.b();
                }
                acbVar.invalidate();
                break;
            case 19:
                ((odb) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 20:
                vdb vdbVar = (vdb) obj;
                vdbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vdbVar.invalidate();
                break;
            case 21:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xk2 xk2Var = ((lhb) obj).c;
                xk2Var.setScaleX(floatValue5);
                xk2Var.setScaleY(floatValue5);
                break;
            case 22:
                lib libVar = (lib) obj;
                libVar.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                libVar.invalidate();
                break;
            case 23:
                qjb qjbVar = (qjb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qjbVar.e.setAlpha(1.0f - floatValue6);
                gi0 gi0Var = qjbVar.b;
                gi0Var.D0.f = floatValue6;
                qjbVar.c.invalidate();
                gi0Var.invalidate();
                break;
            case 24:
                ((clb) obj).M1(valueAnimator);
                break;
            case 25:
                ilb ilbVar = (ilb) obj;
                ilbVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ilbVar.a();
                break;
            case 26:
                vlb vlbVar = (vlb) obj;
                vlbVar.getClass();
                vlbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 27:
                mnb mnbVar = (mnb) obj;
                mnbVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mnbVar.invalidate();
                break;
            case 28:
                av9 av9Var = (av9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) av9Var.d;
                qob qobVar = (qob) arrayList.get(av9Var.c);
                qobVar.n = floatValue7;
                qobVar.invalidate();
                int i2 = av9Var.b;
                if (i2 != -1) {
                    qob qobVar2 = (qob) arrayList.get(i2);
                    qobVar2.n = 1.0f - floatValue7;
                    qobVar2.invalidate();
                    break;
                }
                break;
            default:
                qpb qpbVar = (qpb) obj;
                qpbVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.invalidate();
                qpbVar.requestLayout();
                qpbVar.O.requestLayout();
                break;
        }
    }
}
