// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                c8Var.setTextColor(vo2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(vo2.f(floatValue, -1, -9194260));
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof l8)) {
                        float s = am.s(floatValue2, actionBarPopupWindow$ActionBarPopupWindowLayout.w ? (itemsCount - 1) - i : i, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * am.M(-6.0f));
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
                    float A = (int) ah4.A(1.0f, floatValue3, jbVar.q, jbVar.p * floatValue3);
                    if (!(jbVar instanceof ka2)) {
                        jbVar.a.setTranslationY(A);
                    }
                    jbVar.e(-A, floatValue3, jbVar.s);
                    break;
                }
                break;
            case 5:
                Float f = (Float) valueAnimator.getAnimatedValue();
                f.getClass();
                ((xkc) obj).a(f);
                break;
            case 6:
                ho hoVar = (ho) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hoVar.q = floatValue4;
                r63 r63Var = hoVar.x;
                if (r63Var != null) {
                    floatValue4 = r63Var.getInterpolation(floatValue4);
                }
                hoVar.r = floatValue4;
                hoVar.invalidateSelf();
                Runnable runnable = hoVar.c0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 7:
                ((ms) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                yw ywVar = (yw) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywVar.d.setTextColor(vo2.f(floatValue5, -16777216, -1));
                ywVar.e.setTextColor(vo2.f(floatValue5, -16777216, -1));
                ywVar.f.setTextColor(vo2.f(floatValue5, -16777216, -1));
                break;
            case 9:
                uy uyVar = (uy) obj;
                uyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                uyVar.invalidate();
                break;
            case 10:
                ((dz) obj).invalidate();
                break;
            case 11:
                p30 p30Var = (p30) obj;
                p30Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                p30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 12:
                ad0 ad0Var = (ad0) obj;
                float V1 = am.V1(valueAnimator.getAnimatedFraction(), ad0Var.n);
                int i2 = (int) (255.0f * V1);
                ad0Var.f.setAlpha(i2);
                ad0Var.h.setAlpha(i2);
                ad0Var.r.setAlpha((int) (66.0f * V1));
                ad0Var.s.setAlpha((int) (85.0f * V1));
                ad0Var.w.setAlpha(i2);
                ad0Var.H = V1;
                ad0Var.invalidate();
                break;
            case 13:
                qd0 qd0Var = (qd0) obj;
                qd0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd0Var.d();
                break;
            case 14:
                mi0 mi0Var = (mi0) obj;
                mi0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mi0Var.invalidateSelf();
                break;
            case 15:
                gn0 gn0Var = (gn0) obj;
                gn0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gn0Var.b.invalidate();
                break;
            case 16:
                vn0 vn0Var = (vn0) obj;
                vn0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                vn0Var.invalidate();
                break;
            case 17:
                fq0 fq0Var = (fq0) obj;
                fq0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq0Var.a.run();
                break;
            case 18:
                ts0 ts0Var = (ts0) obj;
                ts0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ts0Var.r.setTranslationY(am.X1(ts0Var.x, -am.M(42.0f), 0));
                ts0Var.n.setTranslationY(am.X1(ts0Var.x, 0, am.M(42.0f)));
                break;
            case 19:
                ((zs0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                gm gmVar = (gm) obj;
                ((uc0) gmVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                gmVar.invalidate();
                break;
            case 21:
                hz0 hz0Var = (hz0) obj;
                hz0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = hz0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                hz0Var.invalidate();
                break;
            case 22:
                oz0 oz0Var = (oz0) obj;
                oz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oz0Var.b.invalidate();
                break;
            case 23:
                e61 e61Var = (e61) obj;
                e61Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e61Var.b();
                break;
            case 24:
                v91 v91Var = (v91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < v91Var.b.getChildCount()) {
                    s91 s91Var = (s91) v91Var.b.getChildAt(i);
                    int i3 = s91.E;
                    s91Var.b(floatValue6);
                    i++;
                }
                break;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 26:
                ad1 ad1Var = (ad1) obj;
                ad1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uc1 uc1Var = ad1Var.f;
                uc1Var.getEditText().setTranslationX(am.X1(ad1Var.o0, ad1Var.getEditTextLeft() + am.M(-26.0f), am.M(2.0f)));
                FrameLayout frameLayout = ad1Var.s;
                frameLayout.setTranslationX(am.X1(ad1Var.o0, -am.M(8.0f), am.M(2.0f)));
                frameLayout.setTranslationY(am.X1(ad1Var.o0, -am.M(8.0f), 0));
                uc1Var.getEmojiButton().setAlpha(ad1Var.o0);
                ad1Var.r.setAlpha((float) Math.pow(ad1Var.o0, 16.0d));
                ad1Var.u(ad1Var.o0);
                wc1 wc1Var = ad1Var.N;
                if (wc1Var != null) {
                    wc1Var.setAlpha((float) Math.pow(ad1Var.o0, 4.0d));
                }
                uc1Var.getEditText().invalidate();
                ad1Var.invalidate();
                break;
            case 27:
                bm1 bm1Var = (bm1) obj;
                bm1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bm1Var.g.a.invalidate();
                break;
            case 28:
                ((l63) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                nt1 nt1Var = (nt1) obj;
                nt1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                nt1Var.invalidate();
                break;
        }
    }
}
