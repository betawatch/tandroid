// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                c8Var.setTextColor(fp2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(fp2.f(floatValue, -1, -9194260));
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
                    float z = (int) ho4.z(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof ma2)) {
                        kbVar.a.setTranslationY(z);
                    }
                    kbVar.e(-z, floatValue3, kbVar.s);
                    break;
                }
                break;
            case 5:
                Float f = (Float) valueAnimator.getAnimatedValue();
                f.getClass();
                ((cqc) obj).a(f);
                break;
            case 6:
                io ioVar = (io) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ioVar.q = floatValue4;
                a73 a73Var = ioVar.x;
                if (a73Var != null) {
                    floatValue4 = a73Var.getInterpolation(floatValue4);
                }
                ioVar.r = floatValue4;
                ioVar.invalidateSelf();
                Runnable runnable = ioVar.c0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 7:
                ((ns) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                zw zwVar = (zw) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zwVar.d.setTextColor(fp2.f(floatValue5, -16777216, -1));
                zwVar.e.setTextColor(fp2.f(floatValue5, -16777216, -1));
                zwVar.f.setTextColor(fp2.f(floatValue5, -16777216, -1));
                break;
            case 9:
                vy vyVar = (vy) obj;
                vyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vyVar.invalidate();
                break;
            case 10:
                ((ez) obj).invalidate();
                break;
            case 11:
                p30 p30Var = (p30) obj;
                p30Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                p30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 12:
                bd0 bd0Var = (bd0) obj;
                float W1 = bm.W1(valueAnimator.getAnimatedFraction(), bd0Var.n);
                int i2 = (int) (255.0f * W1);
                bd0Var.f.setAlpha(i2);
                bd0Var.h.setAlpha(i2);
                bd0Var.r.setAlpha((int) (66.0f * W1));
                bd0Var.s.setAlpha((int) (85.0f * W1));
                bd0Var.w.setAlpha(i2);
                bd0Var.H = W1;
                bd0Var.invalidate();
                break;
            case 13:
                rd0 rd0Var = (rd0) obj;
                rd0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rd0Var.d();
                break;
            case 14:
                mi0 mi0Var = (mi0) obj;
                mi0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mi0Var.invalidateSelf();
                break;
            case 15:
                en0 en0Var = (en0) obj;
                en0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en0Var.b.invalidate();
                break;
            case 16:
                tn0 tn0Var = (tn0) obj;
                tn0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                tn0Var.invalidate();
                break;
            case 17:
                dq0 dq0Var = (dq0) obj;
                dq0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dq0Var.a.run();
                break;
            case 18:
                ps0 ps0Var = (ps0) obj;
                ps0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ps0Var.r.setTranslationY(bm.Y1(ps0Var.x, -bm.M(42.0f), 0));
                ps0Var.n.setTranslationY(bm.Y1(ps0Var.x, 0, bm.M(42.0f)));
                break;
            case 19:
                ((vs0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                hm hmVar = (hm) obj;
                ((vc0) hmVar.K1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                hmVar.invalidate();
                break;
            case 21:
                dz0 dz0Var = (dz0) obj;
                dz0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = dz0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                dz0Var.invalidate();
                break;
            case 22:
                kz0 kz0Var = (kz0) obj;
                kz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kz0Var.b.invalidate();
                break;
            case 23:
                b61 b61Var = (b61) obj;
                b61Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b61Var.b();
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
                uc1Var.getEditText().setTranslationX(bm.Y1(ad1Var.o0, ad1Var.getEditTextLeft() + bm.M(-26.0f), bm.M(2.0f)));
                FrameLayout frameLayout = ad1Var.s;
                frameLayout.setTranslationX(bm.Y1(ad1Var.o0, -bm.M(8.0f), bm.M(2.0f)));
                frameLayout.setTranslationY(bm.Y1(ad1Var.o0, -bm.M(8.0f), 0));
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
                ((u63) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                gt1 gt1Var = (gt1) obj;
                gt1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                gt1Var.invalidate();
                break;
        }
    }
}
