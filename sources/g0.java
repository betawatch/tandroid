// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                c8Var.setTextColor(hp2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(hp2.f(floatValue, -1, -9194260));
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
                    float z = (int) jo4.z(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof na2)) {
                        kbVar.a.setTranslationY(z);
                    }
                    kbVar.e(-z, floatValue3, kbVar.s);
                    break;
                }
                break;
            case 5:
                Float f = (Float) valueAnimator.getAnimatedValue();
                f.getClass();
                ((zmc) obj).a(f);
                break;
            case 6:
                io ioVar = (io) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ioVar.q = floatValue4;
                f73 f73Var = ioVar.x;
                if (f73Var != null) {
                    floatValue4 = f73Var.getInterpolation(floatValue4);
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
                zwVar.d.setTextColor(hp2.f(floatValue5, -16777216, -1));
                zwVar.e.setTextColor(hp2.f(floatValue5, -16777216, -1));
                zwVar.f.setTextColor(hp2.f(floatValue5, -16777216, -1));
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
                float V1 = bm.V1(valueAnimator.getAnimatedFraction(), bd0Var.n);
                int i2 = (int) (255.0f * V1);
                bd0Var.f.setAlpha(i2);
                bd0Var.h.setAlpha(i2);
                bd0Var.r.setAlpha((int) (66.0f * V1));
                bd0Var.s.setAlpha((int) (85.0f * V1));
                bd0Var.w.setAlpha(i2);
                bd0Var.H = V1;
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
                ts0Var.r.setTranslationY(bm.X1(ts0Var.x, -bm.M(42.0f), 0));
                ts0Var.n.setTranslationY(bm.X1(ts0Var.x, 0, bm.M(42.0f)));
                break;
            case 19:
                ((zs0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                hm hmVar = (hm) obj;
                ((vc0) hmVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                hmVar.invalidate();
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
                y91 y91Var = (y91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < y91Var.b.getChildCount()) {
                    v91 v91Var = (v91) y91Var.b.getChildAt(i);
                    int i3 = v91.E;
                    v91Var.b(floatValue6);
                    i++;
                }
                break;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 26:
                dd1 dd1Var = (dd1) obj;
                dd1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc1 xc1Var = dd1Var.f;
                xc1Var.getEditText().setTranslationX(bm.X1(dd1Var.o0, dd1Var.getEditTextLeft() + bm.M(-26.0f), bm.M(2.0f)));
                FrameLayout frameLayout = dd1Var.s;
                frameLayout.setTranslationX(bm.X1(dd1Var.o0, -bm.M(8.0f), bm.M(2.0f)));
                frameLayout.setTranslationY(bm.X1(dd1Var.o0, -bm.M(8.0f), 0));
                xc1Var.getEmojiButton().setAlpha(dd1Var.o0);
                dd1Var.r.setAlpha((float) Math.pow(dd1Var.o0, 16.0d));
                dd1Var.u(dd1Var.o0);
                zc1 zc1Var = dd1Var.N;
                if (zc1Var != null) {
                    zc1Var.setAlpha((float) Math.pow(dd1Var.o0, 4.0d));
                }
                xc1Var.getEditText().invalidate();
                dd1Var.invalidate();
                break;
            case 27:
                em1 em1Var = (em1) obj;
                em1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                em1Var.g.a.invalidate();
                break;
            case 28:
                ((z63) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                nt1 nt1Var = (nt1) obj;
                nt1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                nt1Var.invalidate();
                break;
        }
    }
}
