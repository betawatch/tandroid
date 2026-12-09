// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                        float s = bm.s(floatValue2, actionBarPopupWindow$ActionBarPopupWindowLayout.w ? (itemsCount - 1) - i : i, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * bm.M(-6.0f));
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
                    float A = (int) bh4.A(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof ma2)) {
                        kbVar.a.setTranslationY(A);
                    }
                    kbVar.e(-A, floatValue3, kbVar.s);
                    break;
                }
                break;
            case 5:
                Float f = (Float) valueAnimator.getAnimatedValue();
                f.getClass();
                ((glc) obj).a(f);
                break;
            case 6:
                ho hoVar = (ho) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hoVar.q = floatValue4;
                t63 t63Var = hoVar.x;
                if (t63Var != null) {
                    floatValue4 = t63Var.getInterpolation(floatValue4);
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
                zw zwVar = (zw) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zwVar.d.setTextColor(vo2.f(floatValue5, -16777216, -1));
                zwVar.e.setTextColor(vo2.f(floatValue5, -16777216, -1));
                zwVar.f.setTextColor(vo2.f(floatValue5, -16777216, -1));
                break;
            case 9:
                vy vyVar = (vy) obj;
                vyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vyVar.invalidate();
                break;
            case 10:
                ((fz) obj).invalidate();
                break;
            case 11:
                q30 q30Var = (q30) obj;
                q30Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                q30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 12:
                ((wc0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                ad0 ad0Var = (ad0) obj;
                float V1 = bm.V1(valueAnimator.getAnimatedFraction(), ad0Var.n);
                int i2 = (int) (255.0f * V1);
                ad0Var.f.setAlpha(i2);
                ad0Var.h.setAlpha(i2);
                ad0Var.r.setAlpha((int) (66.0f * V1));
                ad0Var.s.setAlpha((int) (85.0f * V1));
                ad0Var.w.setAlpha(i2);
                ad0Var.H = V1;
                ad0Var.invalidate();
                break;
            case 14:
                qd0 qd0Var = (qd0) obj;
                qd0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd0Var.d();
                break;
            case 15:
                li0 li0Var = (li0) obj;
                li0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                li0Var.invalidateSelf();
                break;
            case 16:
                fn0 fn0Var = (fn0) obj;
                fn0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fn0Var.b.invalidate();
                break;
            case 17:
                un0 un0Var = (un0) obj;
                un0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                un0Var.invalidate();
                break;
            case 18:
                eq0 eq0Var = (eq0) obj;
                eq0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eq0Var.a.run();
                break;
            case 19:
                ss0 ss0Var = (ss0) obj;
                ss0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ss0Var.r.setTranslationY(bm.X1(ss0Var.x, -bm.M(42.0f), 0));
                ss0Var.n.setTranslationY(bm.X1(ss0Var.x, 0, bm.M(42.0f)));
                break;
            case 20:
                ((zs0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 21:
                hm hmVar = (hm) obj;
                ((uc0) hmVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                hmVar.invalidate();
                break;
            case 22:
                hz0 hz0Var = (hz0) obj;
                hz0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = hz0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                hz0Var.invalidate();
                break;
            case 23:
                oz0 oz0Var = (oz0) obj;
                oz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oz0Var.b.invalidate();
                break;
            case 24:
                e61 e61Var = (e61) obj;
                e61Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e61Var.b();
                break;
            case 25:
                v91 v91Var = (v91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < v91Var.b.getChildCount()) {
                    s91 s91Var = (s91) v91Var.b.getChildAt(i);
                    int i3 = s91.E;
                    s91Var.b(floatValue6);
                    i++;
                }
                break;
            case 26:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 27:
                ad1 ad1Var = (ad1) obj;
                ad1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uc1 uc1Var = ad1Var.f;
                uc1Var.getEditText().setTranslationX(bm.X1(ad1Var.o0, ad1Var.getEditTextLeft() + bm.M(-26.0f), bm.M(2.0f)));
                FrameLayout frameLayout = ad1Var.s;
                frameLayout.setTranslationX(bm.X1(ad1Var.o0, -bm.M(8.0f), bm.M(2.0f)));
                frameLayout.setTranslationY(bm.X1(ad1Var.o0, -bm.M(8.0f), 0));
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
            case 28:
                rj1 rj1Var = (rj1) obj;
                rj1Var.b.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                rj1Var.b.invalidateSelf();
                break;
            default:
                em1 em1Var = (em1) obj;
                em1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                em1Var.g.a.invalidate();
                break;
        }
    }
}
