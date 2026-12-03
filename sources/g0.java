// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                a8Var.setTextColor(mo2.f(floatValue, -1, -9194260));
                a8Var.setIconColor(mo2.f(floatValue, -1, -9194260));
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof j8)) {
                        float s = pl.s(floatValue2, actionBarPopupWindow$ActionBarPopupWindowLayout.w ? (itemsCount - 1) - i : i, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * pl.M(-6.0f));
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
                    float z = (int) en4.z(1.0f, floatValue3, hbVar.q, hbVar.p * floatValue3);
                    if (!(hbVar instanceof ea2)) {
                        hbVar.a.setTranslationY(z);
                    }
                    hbVar.e(-z, floatValue3, hbVar.s);
                    break;
                }
                break;
            case 5:
                un unVar = (un) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                unVar.q = floatValue4;
                k63 k63Var = unVar.x;
                if (k63Var != null) {
                    floatValue4 = k63Var.getInterpolation(floatValue4);
                }
                unVar.r = floatValue4;
                unVar.invalidateSelf();
                Runnable runnable = unVar.c0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                ((as) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                pw pwVar = (pw) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pwVar.d.setTextColor(mo2.f(floatValue5, -16777216, -1));
                pwVar.e.setTextColor(mo2.f(floatValue5, -16777216, -1));
                pwVar.f.setTextColor(mo2.f(floatValue5, -16777216, -1));
                break;
            case 8:
                ly lyVar = (ly) obj;
                lyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                lyVar.invalidate();
                break;
            case 9:
                ((uy) obj).invalidate();
                break;
            case 10:
                g30 g30Var = (g30) obj;
                g30Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                g30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 11:
                ((mc0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                qc0 qc0Var = (qc0) obj;
                float U1 = pl.U1(valueAnimator.getAnimatedFraction(), qc0Var.n);
                int i2 = (int) (255.0f * U1);
                qc0Var.f.setAlpha(i2);
                qc0Var.h.setAlpha(i2);
                qc0Var.r.setAlpha((int) (66.0f * U1));
                qc0Var.s.setAlpha((int) (85.0f * U1));
                qc0Var.w.setAlpha(i2);
                qc0Var.H = U1;
                qc0Var.invalidate();
                break;
            case 13:
                gd0 gd0Var = (gd0) obj;
                gd0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd0Var.d();
                break;
            case 14:
                bi0 bi0Var = (bi0) obj;
                bi0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bi0Var.invalidateSelf();
                break;
            case 15:
                vm0 vm0Var = (vm0) obj;
                vm0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vm0Var.b.invalidate();
                break;
            case 16:
                kn0 kn0Var = (kn0) obj;
                kn0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                kn0Var.invalidate();
                break;
            case 17:
                up0 up0Var = (up0) obj;
                up0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up0Var.a.run();
                break;
            case 18:
                is0 is0Var = (is0) obj;
                is0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                is0Var.r.setTranslationY(pl.W1(is0Var.x, -pl.M(42.0f), 0));
                is0Var.n.setTranslationY(pl.W1(is0Var.x, 0, pl.M(42.0f)));
                break;
            case 19:
                ((ps0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                vl vlVar = (vl) obj;
                ((kc0) vlVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vlVar.invalidate();
                break;
            case 21:
                xy0 xy0Var = (xy0) obj;
                xy0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = xy0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                xy0Var.invalidate();
                break;
            case 22:
                ez0 ez0Var = (ez0) obj;
                ez0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ez0Var.b.invalidate();
                break;
            case 23:
                u51 u51Var = (u51) obj;
                u51Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u51Var.b();
                break;
            case 24:
                k91 k91Var = (k91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < k91Var.b.getChildCount()) {
                    h91 h91Var = (h91) k91Var.b.getChildAt(i);
                    int i3 = h91.E;
                    h91Var.b(floatValue6);
                    i++;
                }
                break;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 26:
                qc1 qc1Var = (qc1) obj;
                qc1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc1 kc1Var = qc1Var.f;
                kc1Var.getEditText().setTranslationX(pl.W1(qc1Var.o0, qc1Var.getEditTextLeft() + pl.M(-26.0f), pl.M(2.0f)));
                FrameLayout frameLayout = qc1Var.s;
                frameLayout.setTranslationX(pl.W1(qc1Var.o0, -pl.M(8.0f), pl.M(2.0f)));
                frameLayout.setTranslationY(pl.W1(qc1Var.o0, -pl.M(8.0f), 0));
                kc1Var.getEmojiButton().setAlpha(qc1Var.o0);
                qc1Var.r.setAlpha((float) Math.pow(qc1Var.o0, 16.0d));
                qc1Var.u(qc1Var.o0);
                mc1 mc1Var = qc1Var.N;
                if (mc1Var != null) {
                    mc1Var.setAlpha((float) Math.pow(qc1Var.o0, 4.0d));
                }
                kc1Var.getEditText().invalidate();
                qc1Var.invalidate();
                break;
            case 27:
                ij1 ij1Var = (ij1) obj;
                ij1Var.b.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ij1Var.b.invalidateSelf();
                break;
            case 28:
                ul1 ul1Var = (ul1) obj;
                ul1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul1Var.g.a.invalidate();
                break;
            default:
                ((e63) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
