// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                w7 w7Var = (w7) obj;
                w7Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w7Var.invalidate();
                break;
            case 2:
                a8 a8Var = (a8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a8Var.setTextColor(fn2.f(floatValue, -1, -9194260));
                a8Var.setIconColor(fn2.f(floatValue, -1, -9194260));
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof j8)) {
                        float s = hl.s(floatValue2, actionBarPopupWindow$ActionBarPopupWindowLayout.w ? (itemsCount - 1) - i : i, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * hl.M(-6.0f));
                        childAt.setAlpha(s * (childAt.isEnabled() ? 1.0f : 0.5f));
                    }
                    i++;
                }
                break;
            case 4:
                hb hbVar = (hb) obj;
                if (!hbVar.e) {
                    float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (hbVar.r) {
                        floatValue3 = 1.0f - floatValue3;
                    }
                    float A = (int) se4.A(1.0f, floatValue3, hbVar.q, hbVar.p * floatValue3);
                    if (!(hbVar instanceof w82)) {
                        hbVar.a.setTranslationY(A);
                    }
                    hbVar.e(-A, floatValue3, hbVar.s);
                    break;
                }
                break;
            case 5:
                hn hnVar = (hn) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hnVar.q = floatValue4;
                v43 v43Var = hnVar.x;
                if (v43Var != null) {
                    floatValue4 = v43Var.getInterpolation(floatValue4);
                }
                hnVar.r = floatValue4;
                hnVar.invalidateSelf();
                Runnable runnable = hnVar.c0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                ((nr) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                cw cwVar = (cw) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cwVar.d.setTextColor(fn2.f(floatValue5, -16777216, -1));
                cwVar.e.setTextColor(fn2.f(floatValue5, -16777216, -1));
                cwVar.f.setTextColor(fn2.f(floatValue5, -16777216, -1));
                break;
            case 8:
                xx xxVar = (xx) obj;
                xxVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                xxVar.invalidate();
                break;
            case 9:
                i20 i20Var = (i20) obj;
                i20Var.C1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                i20Var.F1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 10:
                ((ob0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                sb0 sb0Var = (sb0) obj;
                float T1 = hl.T1(valueAnimator.getAnimatedFraction(), sb0Var.n);
                int i2 = (int) (255.0f * T1);
                sb0Var.f.setAlpha(i2);
                sb0Var.h.setAlpha(i2);
                sb0Var.r.setAlpha((int) (66.0f * T1));
                sb0Var.s.setAlpha((int) (85.0f * T1));
                sb0Var.w.setAlpha(i2);
                sb0Var.H = T1;
                sb0Var.invalidate();
                break;
            case 12:
                ic0 ic0Var = (ic0) obj;
                ic0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ic0Var.d();
                break;
            case 13:
                dh0 dh0Var = (dh0) obj;
                dh0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dh0Var.invalidateSelf();
                break;
            case 14:
                xl0 xl0Var = (xl0) obj;
                xl0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xl0Var.b.invalidate();
                break;
            case 15:
                mm0 mm0Var = (mm0) obj;
                mm0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mm0Var.invalidate();
                break;
            case 16:
                wo0 wo0Var = (wo0) obj;
                wo0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo0Var.a.run();
                break;
            case 17:
                kr0 kr0Var = (kr0) obj;
                kr0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr0Var.r.setTranslationY(hl.V1(kr0Var.x, -hl.M(42.0f), 0));
                kr0Var.n.setTranslationY(hl.V1(kr0Var.x, 0, hl.M(42.0f)));
                break;
            case 18:
                ((rr0) obj).m0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 19:
                nl nlVar = (nl) obj;
                ((mb0) nlVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                nlVar.invalidate();
                break;
            case 20:
                zx0 zx0Var = (zx0) obj;
                zx0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = zx0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                zx0Var.invalidate();
                break;
            case 21:
                gy0 gy0Var = (gy0) obj;
                gy0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gy0Var.b.invalidate();
                break;
            case 22:
                w41 w41Var = (w41) obj;
                w41Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w41Var.b();
                break;
            case 23:
                l81 l81Var = (l81) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < l81Var.b.getChildCount()) {
                    i81 i81Var = (i81) l81Var.b.getChildAt(i);
                    int i3 = i81.E;
                    i81Var.b(floatValue6);
                    i++;
                }
                break;
            case 24:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 25:
                sb1 sb1Var = (sb1) obj;
                sb1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mb1 mb1Var = sb1Var.f;
                mb1Var.getEditText().setTranslationX(hl.V1(sb1Var.o0, sb1Var.getEditTextLeft() + hl.M(-26.0f), hl.M(2.0f)));
                FrameLayout frameLayout = sb1Var.s;
                frameLayout.setTranslationX(hl.V1(sb1Var.o0, -hl.M(8.0f), hl.M(2.0f)));
                frameLayout.setTranslationY(hl.V1(sb1Var.o0, -hl.M(8.0f), 0));
                mb1Var.getEmojiButton().setAlpha(sb1Var.o0);
                sb1Var.r.setAlpha((float) Math.pow(sb1Var.o0, 16.0d));
                sb1Var.u(sb1Var.o0);
                ob1 ob1Var = sb1Var.N;
                if (ob1Var != null) {
                    ob1Var.setAlpha((float) Math.pow(sb1Var.o0, 4.0d));
                }
                mb1Var.getEditText().invalidate();
                sb1Var.invalidate();
                break;
            case 26:
                ii1 ii1Var = (ii1) obj;
                ii1Var.b.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ii1Var.b.invalidateSelf();
                break;
            case 27:
                uk1 uk1Var = (uk1) obj;
                uk1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uk1Var.g.a.invalidate();
                break;
            case 28:
                ((p43) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                is1 is1Var = (is1) obj;
                is1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                is1Var.invalidate();
                break;
        }
    }
}
