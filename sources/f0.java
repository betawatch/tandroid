// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f0(Object obj, byte b) {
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
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                h0Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h0Var.requestLayout();
                break;
            case 1:
                y7 y7Var = (y7) obj;
                y7Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7Var.invalidate();
                break;
            case 2:
                c8 c8Var = (c8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8Var.setTextColor(en2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(en2.f(floatValue, -1, -9194260));
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
                    if (!(childAt instanceof l8)) {
                        float s = pm.s(floatValue2, actionBarPopupWindow$ActionBarPopupWindowLayout.w ? (itemsCount - 1) - i : i, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * pm.M(-6.0f));
                        childAt.setAlpha(s * (childAt.isEnabled() ? 1.0f : 0.5f));
                    }
                    i++;
                }
                break;
            case 4:
                kb kbVar = (kb) obj;
                if (!kbVar.e) {
                    float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (kbVar.r) {
                        floatValue3 = 1.0f - floatValue3;
                    }
                    float A = (int) of4.A(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof b92)) {
                        kbVar.a.setTranslationY(A);
                    }
                    kbVar.e(-A, floatValue3, kbVar.s);
                    break;
                }
                break;
            case 5:
                kc kcVar = (kc) obj;
                kcVar.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kcVar.a();
                kcVar.requestLayout();
                break;
            case 6:
                Float f = (Float) valueAnimator.getAnimatedValue();
                f.getClass();
                ((yjf) obj).a(f);
                break;
            case 7:
                wo woVar = (wo) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                woVar.q = floatValue4;
                t43 t43Var = woVar.x;
                if (t43Var != null) {
                    floatValue4 = t43Var.getInterpolation(floatValue4);
                }
                woVar.r = floatValue4;
                woVar.invalidateSelf();
                Runnable runnable = woVar.c0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 8:
                ((bt) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                hx hxVar = (hx) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hxVar.d.setTextColor(en2.f(floatValue5, -16777216, -1));
                hxVar.e.setTextColor(en2.f(floatValue5, -16777216, -1));
                hxVar.f.setTextColor(en2.f(floatValue5, -16777216, -1));
                break;
            case 10:
                gz gzVar = (gz) obj;
                gzVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                gzVar.invalidate();
                break;
            case 11:
                ((qz) obj).invalidate();
                break;
            case 12:
                e40 e40Var = (e40) obj;
                e40Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                e40Var.E1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 13:
                od0 od0Var = (od0) obj;
                float W1 = pm.W1(valueAnimator.getAnimatedFraction(), od0Var.n);
                int i2 = (int) (255.0f * W1);
                od0Var.f.setAlpha(i2);
                od0Var.h.setAlpha(i2);
                od0Var.r.setAlpha((int) (66.0f * W1));
                od0Var.s.setAlpha((int) (85.0f * W1));
                od0Var.w.setAlpha(i2);
                od0Var.K = W1;
                od0Var.invalidate();
                break;
            case 14:
                ce0 ce0Var = (ce0) obj;
                ce0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ce0Var.d();
                break;
            case 15:
                wi0 wi0Var = (wi0) obj;
                wi0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wi0Var.invalidateSelf();
                break;
            case 16:
                rn0 rn0Var = (rn0) obj;
                rn0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rn0Var.b.invalidate();
                break;
            case 17:
                go0 go0Var = (go0) obj;
                go0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                go0Var.invalidate();
                break;
            case 18:
                kq0 kq0Var = (kq0) obj;
                kq0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kq0Var.a.run();
                break;
            case 19:
                us0 us0Var = (us0) obj;
                us0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                us0Var.r.setTranslationY(pm.Y1(us0Var.x, -pm.M(42.0f), 0));
                us0Var.n.setTranslationY(pm.Y1(us0Var.x, 0, pm.M(42.0f)));
                break;
            case 20:
                ((zs0) obj).u0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 21:
                vm vmVar = (vm) obj;
                ((jd0) vmVar.R1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vmVar.invalidate();
                break;
            case 22:
                dz0 dz0Var = (dz0) obj;
                dz0Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = dz0Var.M.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                dz0Var.invalidate();
                break;
            case 23:
                lz0 lz0Var = (lz0) obj;
                lz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lz0Var.b.invalidate();
                break;
            case 24:
                a61 a61Var = (a61) obj;
                a61Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a61Var.b();
                break;
            case 25:
                q91 q91Var = (q91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < q91Var.b.getChildCount()) {
                    n91 n91Var = (n91) q91Var.b.getChildAt(i);
                    int i3 = n91.H;
                    n91Var.b(floatValue6);
                    i++;
                }
                break;
            case 26:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 27:
                qc1 qc1Var = (qc1) obj;
                qc1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lc1 lc1Var = qc1Var.f;
                lc1Var.getEditText().setTranslationX(pm.Y1(qc1Var.r0, qc1Var.getEditTextLeft() + pm.M(-26.0f), pm.M(2.0f)));
                FrameLayout frameLayout = qc1Var.s;
                frameLayout.setTranslationX(pm.Y1(qc1Var.r0, -pm.M(8.0f), pm.M(2.0f)));
                frameLayout.setTranslationY(pm.Y1(qc1Var.r0, -pm.M(8.0f), 0));
                lc1Var.getEmojiButton().setAlpha(qc1Var.r0);
                qc1Var.r.setAlpha((float) Math.pow(qc1Var.r0, 16.0d));
                qc1Var.u(qc1Var.r0);
                mc1 mc1Var = qc1Var.Q;
                if (mc1Var != null) {
                    mc1Var.setAlpha((float) Math.pow(qc1Var.r0, 4.0d));
                }
                lc1Var.getEditText().invalidate();
                qc1Var.invalidate();
                break;
            case 28:
                pl1 pl1Var = (pl1) obj;
                pl1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pl1Var.g.a.invalidate();
                break;
            default:
                ((n43) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
