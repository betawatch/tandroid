// default package

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aaa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aaa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        g3b g3bVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                faa faaVar = (faa) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                faaVar.M = floatValue;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = faaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue);
                jyb jybVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(faaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(faaVar.M, i, itemsCount, 4.0f);
                    jybVar.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    jybVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 1:
                ((wba) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                mca mcaVar = (mca) obj;
                mcaVar.r = ((Float) mcaVar.x.getAnimatedValue()).floatValue();
                mcaVar.invalidate();
                break;
            case 3:
                bda bdaVar = (bda) obj;
                bdaVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bdaVar.e.setTranslationY(((-bdaVar.d) + bdaVar.getMeasuredHeight()) - bdaVar.w);
                break;
            case 4:
                zga zgaVar = (zga) obj;
                zgaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zgaVar.invalidate();
                break;
            case 5:
                ((wka) obj).m0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 6:
                tma tmaVar = (tma) obj;
                qna qnaVar = tmaVar.b;
                qnaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qnaVar.i1.invalidate();
                tmaVar.invalidate();
                break;
            case 7:
                ((vw3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                nsa nsaVar = (nsa) obj;
                nsaVar.X0(nsaVar.getTabProgress());
                break;
            case 9:
                ((gra) obj).h.invalidate();
                break;
            case 10:
                qsa qsaVar = (qsa) obj;
                qsaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qsaVar.invalidate();
                break;
            case 11:
                jva jvaVar = (jva) obj;
                jvaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jvaVar.invalidate();
                break;
            case 12:
                owa owaVar = (owa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                owaVar.w = floatValue2;
                colorMatrix.setSaturation(floatValue2);
                if (vxb.I.o()) {
                    bm.h(colorMatrix, (1.0f - owaVar.w) * (-0.3f));
                }
                owaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 13:
                p4b p4bVar = (p4b) obj;
                p4bVar.W2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p4bVar.L1();
                break;
            case 14:
                ((n3b) obj).h.invalidate();
                break;
            case 15:
                h3b h3bVar = (h3b) obj;
                h3bVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h3bVar.F = floatValue3;
                if (floatValue3 >= 0.8f && (g3bVar = h3bVar.I) != null && (z = g3bVar.l) && z) {
                    g3bVar.l = false;
                    g3bVar.b();
                }
                h3bVar.invalidate();
                break;
            case 16:
                ((w4b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 17:
                d5b d5bVar = (d5b) obj;
                d5bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d5bVar.invalidate();
                break;
            case 18:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bj2 bj2Var = ((t8b) obj).c;
                bj2Var.setScaleX(floatValue4);
                bj2Var.setScaleY(floatValue4);
                break;
            case 19:
                u9b u9bVar = (u9b) obj;
                u9bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9bVar.invalidate();
                break;
            case 20:
                zab zabVar = (zab) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zabVar.e.setAlpha(1.0f - floatValue5);
                xg0 xg0Var = zabVar.b;
                xg0Var.A0.f = floatValue5;
                zabVar.c.invalidate();
                xg0Var.invalidate();
                break;
            case 21:
                ((ncb) obj).K1(valueAnimator);
                break;
            case 22:
                tcb tcbVar = (tcb) obj;
                tcbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tcbVar.a();
                break;
            case 23:
                fdb fdbVar = (fdb) obj;
                fdbVar.getClass();
                fdbVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 24:
                web webVar = (web) obj;
                webVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                webVar.invalidate();
                break;
            case 25:
                jn9 jn9Var = (jn9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) jn9Var.d;
                bgb bgbVar = (bgb) arrayList.get(jn9Var.c);
                bgbVar.n = floatValue6;
                bgbVar.invalidate();
                int i2 = jn9Var.b;
                if (i2 != -1) {
                    bgb bgbVar2 = (bgb) arrayList.get(i2);
                    bgbVar2.n = 1.0f - floatValue6;
                    bgbVar2.invalidate();
                    break;
                }
                break;
            case 26:
                ahb ahbVar = (ahb) obj;
                ahbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ahbVar.invalidate();
                ahbVar.requestLayout();
                ahbVar.L.requestLayout();
                break;
            case 27:
                fib fibVar = (fib) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fibVar.E = floatValue7;
                u1 u1Var = fibVar.c;
                u1Var.setAlpha(floatValue7);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, fibVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, fibVar.E));
                fibVar.b.invalidate();
                break;
            case 28:
                rib ribVar = (rib) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ribVar.r = floatValue8;
                qmc qmcVar = ribVar.y;
                if (qmcVar != null) {
                    qmcVar.a(Float.valueOf(Utilities.i(floatValue8, 1.0f, -1.0f)));
                }
                ribVar.a.invalidate();
                break;
            default:
                ((ljb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
