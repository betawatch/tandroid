// default package

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class f8a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f8a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        n3b n3bVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i8a i8aVar = (i8a) obj;
                i8aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (i8aVar.W) {
                    i8aVar.R.invalidate();
                    break;
                }
                break;
            case 1:
                ((haa) obj).e.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                iaa iaaVar = (iaa) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iaaVar.r = floatValue;
                View view = iaaVar.e;
                if (view != null) {
                    view.setAlpha(floatValue);
                    break;
                } else {
                    mm3 mm3Var = iaaVar.d;
                    if (mm3Var != null) {
                        mm3Var.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                mba mbaVar = (mba) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mbaVar.P = floatValue2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = mbaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue2);
                mme mmeVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(i63.g.getInterpolation(mbaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = nm.s(mbaVar.P, i, itemsCount, 4.0f);
                    mmeVar.getChildAt(i).setTranslationY((1.0f - s) * nm.M(-12.0f));
                    mmeVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 4:
                ((yca) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                oda odaVar = (oda) obj;
                odaVar.r = ((Float) odaVar.x.getAnimatedValue()).floatValue();
                odaVar.invalidate();
                break;
            case 6:
                dea deaVar = (dea) obj;
                deaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                deaVar.e.setTranslationY(((-deaVar.d) + deaVar.getMeasuredHeight()) - deaVar.w);
                break;
            case 7:
                zha zhaVar = (zha) obj;
                zhaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zhaVar.invalidate();
                break;
            case 8:
                ((ula) obj).t0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                rna rnaVar = (rna) obj;
                noa noaVar = rnaVar.b;
                noaVar.o2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                noaVar.l1.invalidate();
                rnaVar.invalidate();
                break;
            case 10:
                ((ox3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                nsa nsaVar = (nsa) obj;
                nsaVar.a1(nsaVar.getTabProgress());
                break;
            case 12:
                ((lra) obj).h.invalidate();
                break;
            case 13:
                qsa qsaVar = (qsa) obj;
                qsaVar.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qsaVar.invalidate();
                break;
            case 14:
                rva rvaVar = (rva) obj;
                rvaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rvaVar.invalidate();
                break;
            case 15:
                zwa zwaVar = (zwa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zwaVar.w = floatValue3;
                colorMatrix.setSaturation(floatValue3);
                if (yle.I.o()) {
                    nm.h(colorMatrix, (1.0f - zwaVar.w) * (-0.3f));
                }
                zwaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 16:
                v4b v4bVar = (v4b) obj;
                v4bVar.c3.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v4bVar.O1();
                break;
            case 17:
                ((u3b) obj).h.invalidate();
                break;
            case 18:
                o3b o3bVar = (o3b) obj;
                o3bVar.getClass();
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o3bVar.I = floatValue4;
                if (floatValue4 >= 0.8f && (n3bVar = o3bVar.L) != null && (z = n3bVar.l) && z) {
                    n3bVar.l = false;
                    n3bVar.b();
                }
                o3bVar.invalidate();
                break;
            case 19:
                ((c5b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 20:
                j5b j5bVar = (j5b) obj;
                j5bVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j5bVar.invalidate();
                break;
            case 21:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mi2 mi2Var = ((z8b) obj).c;
                mi2Var.setScaleX(floatValue5);
                mi2Var.setScaleY(floatValue5);
                break;
            case 22:
                z9b z9bVar = (z9b) obj;
                z9bVar.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z9bVar.invalidate();
                break;
            case 23:
                dbb dbbVar = (dbb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dbbVar.e.setAlpha(1.0f - floatValue6);
                nh0 nh0Var = dbbVar.b;
                nh0Var.D0.f = floatValue6;
                dbbVar.c.invalidate();
                nh0Var.invalidate();
                break;
            case 24:
                ((mcb) obj).M1(valueAnimator);
                break;
            case 25:
                scb scbVar = (scb) obj;
                scbVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scbVar.a();
                break;
            case 26:
                fdb fdbVar = (fdb) obj;
                fdbVar.getClass();
                fdbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 27:
                veb vebVar = (veb) obj;
                vebVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vebVar.invalidate();
                break;
            case 28:
                mo9 mo9Var = (mo9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) mo9Var.d;
                agb agbVar = (agb) arrayList.get(mo9Var.c);
                agbVar.n = floatValue7;
                agbVar.invalidate();
                int i2 = mo9Var.b;
                if (i2 != -1) {
                    agb agbVar2 = (agb) arrayList.get(i2);
                    agbVar2.n = 1.0f - floatValue7;
                    agbVar2.invalidate();
                    break;
                }
                break;
            default:
                ygb ygbVar = (ygb) obj;
                ygbVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ygbVar.invalidate();
                ygbVar.requestLayout();
                ygbVar.O.requestLayout();
                break;
        }
    }
}
