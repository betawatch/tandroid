// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class g0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                i0 i0Var = (i0) obj;
                i0Var.getClass();
                i0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i0Var.requestLayout();
                break;
            case 1:
                y7 y7Var = (y7) obj;
                y7Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7Var.invalidate();
                break;
            case 2:
                c8 c8Var = (c8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8Var.setTextColor(qo2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(qo2.f(floatValue, -1, -9194260));
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof l8)) {
                        float s = ul.s(floatValue2, actionBarPopupWindow$ActionBarPopupWindowLayout.w ? (itemsCount - 1) - i : i, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * ul.M(-6.0f));
                        childAt.setAlpha(s * (childAt.isEnabled() ? 1.0f : 0.5f));
                    }
                    i++;
                }
                break;
            case 4:
                jb jbVar = (jb) obj;
                if (!jbVar.e) {
                    float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (jbVar.r) {
                        floatValue3 = 1.0f - floatValue3;
                    }
                    float A = (int) xg4.A(1.0f, floatValue3, jbVar.q, jbVar.p * floatValue3);
                    if (!(jbVar instanceof ia2)) {
                        jbVar.a.setTranslationY(A);
                    }
                    jbVar.e(-A, floatValue3, jbVar.s);
                    break;
                }
                break;
            case 5:
                zn znVar = (zn) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                znVar.q = floatValue4;
                n63 n63Var = znVar.x;
                if (n63Var != null) {
                    floatValue4 = n63Var.getInterpolation(floatValue4);
                }
                znVar.r = floatValue4;
                znVar.invalidateSelf();
                Runnable runnable = znVar.c0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                ((fs) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                uw uwVar = (uw) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uwVar.d.setTextColor(qo2.f(floatValue5, -16777216, -1));
                uwVar.e.setTextColor(qo2.f(floatValue5, -16777216, -1));
                uwVar.f.setTextColor(qo2.f(floatValue5, -16777216, -1));
                break;
            case 8:
                qy qyVar = (qy) obj;
                qyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                qyVar.invalidate();
                break;
            case 9:
                ((zy) obj).invalidate();
                break;
            case 10:
                l30 l30Var = (l30) obj;
                l30Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                l30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 11:
                ((rc0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                vc0 vc0Var = (vc0) obj;
                float U1 = ul.U1(valueAnimator.getAnimatedFraction(), vc0Var.n);
                int i2 = (int) (255.0f * U1);
                vc0Var.f.setAlpha(i2);
                vc0Var.h.setAlpha(i2);
                vc0Var.r.setAlpha((int) (66.0f * U1));
                vc0Var.s.setAlpha((int) (85.0f * U1));
                vc0Var.w.setAlpha(i2);
                vc0Var.H = U1;
                vc0Var.invalidate();
                break;
            case 13:
                ld0 ld0Var = (ld0) obj;
                ld0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld0Var.d();
                break;
            case 14:
                gi0 gi0Var = (gi0) obj;
                gi0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0Var.invalidateSelf();
                break;
            case 15:
                an0 an0Var = (an0) obj;
                an0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                an0Var.b.invalidate();
                break;
            case 16:
                pn0 pn0Var = (pn0) obj;
                pn0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                pn0Var.invalidate();
                break;
            case 17:
                zp0 zp0Var = (zp0) obj;
                zp0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zp0Var.a.run();
                break;
            case 18:
                ns0 ns0Var = (ns0) obj;
                ns0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ns0Var.r.setTranslationY(ul.W1(ns0Var.x, -ul.M(42.0f), 0));
                ns0Var.n.setTranslationY(ul.W1(ns0Var.x, 0, ul.M(42.0f)));
                break;
            case 19:
                ((us0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                am amVar = (am) obj;
                ((pc0) amVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                amVar.invalidate();
                break;
            case 21:
                cz0 cz0Var = (cz0) obj;
                cz0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = cz0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                cz0Var.invalidate();
                break;
            case 22:
                jz0 jz0Var = (jz0) obj;
                jz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jz0Var.b.invalidate();
                break;
            case 23:
                z51 z51Var = (z51) obj;
                z51Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z51Var.b();
                break;
            case 24:
                p91 p91Var = (p91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < p91Var.b.getChildCount()) {
                    m91 m91Var = (m91) p91Var.b.getChildAt(i);
                    int i3 = m91.E;
                    m91Var.b(floatValue6);
                    i++;
                }
                break;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 26:
                vc1 vc1Var = (vc1) obj;
                vc1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pc1 pc1Var = vc1Var.f;
                pc1Var.getEditText().setTranslationX(ul.W1(vc1Var.o0, vc1Var.getEditTextLeft() + ul.M(-26.0f), ul.M(2.0f)));
                FrameLayout frameLayout = vc1Var.s;
                frameLayout.setTranslationX(ul.W1(vc1Var.o0, -ul.M(8.0f), ul.M(2.0f)));
                frameLayout.setTranslationY(ul.W1(vc1Var.o0, -ul.M(8.0f), 0));
                pc1Var.getEmojiButton().setAlpha(vc1Var.o0);
                vc1Var.r.setAlpha((float) Math.pow(vc1Var.o0, 16.0d));
                vc1Var.u(vc1Var.o0);
                rc1 rc1Var = vc1Var.N;
                if (rc1Var != null) {
                    rc1Var.setAlpha((float) Math.pow(vc1Var.o0, 4.0d));
                }
                pc1Var.getEditText().invalidate();
                vc1Var.invalidate();
                break;
            case 27:
                nj1 nj1Var = (nj1) obj;
                nj1Var.b.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                nj1Var.b.invalidateSelf();
                break;
            case 28:
                zl1 zl1Var = (zl1) obj;
                zl1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zl1Var.g.a.invalidate();
                break;
            default:
                ((h63) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
