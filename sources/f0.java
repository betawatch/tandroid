// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                c8Var.setTextColor(mr2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(mr2.f(floatValue, -1, -9194260));
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
                    if (!(childAt instanceof l8)) {
                        float s = cn.s(floatValue2, actionBarPopupWindow$ActionBarPopupWindowLayout.w ? (itemsCount - 1) - i : i, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * cn.M(-6.0f));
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
                    float z = (int) pl4.z(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof pc2)) {
                        kbVar.a.setTranslationY(z);
                    }
                    kbVar.e(-z, floatValue3, kbVar.s);
                    break;
                }
                break;
            case 5:
                mc mcVar = (mc) obj;
                mcVar.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mcVar.a();
                mcVar.requestLayout();
                break;
            case 6:
                Float f = (Float) valueAnimator.getAnimatedValue();
                f.getClass();
                ((cxc) obj).a(f);
                break;
            case 7:
                jp jpVar = (jp) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jpVar.q = floatValue4;
                k93 k93Var = jpVar.x;
                if (k93Var != null) {
                    floatValue4 = k93Var.getInterpolation(floatValue4);
                }
                jpVar.r = floatValue4;
                jpVar.invalidateSelf();
                Runnable runnable = jpVar.c0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 8:
                ((pt) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                cy cyVar = (cy) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cyVar.d.setTextColor(mr2.f(floatValue5, -16777216, -1));
                cyVar.e.setTextColor(mr2.f(floatValue5, -16777216, -1));
                cyVar.f.setTextColor(mr2.f(floatValue5, -16777216, -1));
                break;
            case 10:
                b00 b00Var = (b00) obj;
                b00Var.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                b00Var.invalidate();
                break;
            case 11:
                ((l00) obj).invalidate();
                break;
            case 12:
                a50 a50Var = (a50) obj;
                a50Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                a50Var.E1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 13:
                me0 me0Var = (me0) obj;
                float W1 = cn.W1(valueAnimator.getAnimatedFraction(), me0Var.n);
                int i2 = (int) (255.0f * W1);
                me0Var.f.setAlpha(i2);
                me0Var.h.setAlpha(i2);
                me0Var.r.setAlpha((int) (66.0f * W1));
                me0Var.s.setAlpha((int) (85.0f * W1));
                me0Var.w.setAlpha(i2);
                me0Var.K = W1;
                me0Var.invalidate();
                break;
            case 14:
                cf0 cf0Var = (cf0) obj;
                cf0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cf0Var.d();
                break;
            case 15:
                yj0 yj0Var = (yj0) obj;
                yj0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yj0Var.invalidateSelf();
                break;
            case 16:
                wo0 wo0Var = (wo0) obj;
                wo0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo0Var.b.invalidate();
                break;
            case 17:
                lp0 lp0Var = (lp0) obj;
                lp0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                lp0Var.invalidate();
                break;
            case 18:
                ur0 ur0Var = (ur0) obj;
                ur0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ur0Var.a.run();
                break;
            case 19:
                gu0 gu0Var = (gu0) obj;
                gu0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gu0Var.r.setTranslationY(cn.Y1(gu0Var.x, -cn.M(42.0f), 0));
                gu0Var.n.setTranslationY(cn.Y1(gu0Var.x, 0, cn.M(42.0f)));
                break;
            case 20:
                ((mu0) obj).v0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 21:
                in inVar = (in) obj;
                ((ge0) inVar.R1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                inVar.invalidate();
                break;
            case 22:
                u01 u01Var = (u01) obj;
                u01Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = u01Var.M.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                u01Var.invalidate();
                break;
            case 23:
                b11 b11Var = (b11) obj;
                b11Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b11Var.b.invalidate();
                break;
            case 24:
                t71 t71Var = (t71) obj;
                t71Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t71Var.b();
                break;
            case 25:
                mb1 mb1Var = (mb1) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < mb1Var.b.getChildCount()) {
                    jb1 jb1Var = (jb1) mb1Var.b.getChildAt(i);
                    int i3 = jb1.H;
                    jb1Var.b(floatValue6);
                    i++;
                }
                break;
            case 26:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 27:
                re1 re1Var = (re1) obj;
                re1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                le1 le1Var = re1Var.f;
                le1Var.getEditText().setTranslationX(cn.Y1(re1Var.r0, re1Var.getEditTextLeft() + cn.M(-26.0f), cn.M(2.0f)));
                FrameLayout frameLayout = re1Var.s;
                frameLayout.setTranslationX(cn.Y1(re1Var.r0, -cn.M(8.0f), cn.M(2.0f)));
                frameLayout.setTranslationY(cn.Y1(re1Var.r0, -cn.M(8.0f), 0));
                le1Var.getEmojiButton().setAlpha(re1Var.r0);
                re1Var.r.setAlpha((float) Math.pow(re1Var.r0, 16.0d));
                re1Var.u(re1Var.r0);
                ne1 ne1Var = re1Var.Q;
                if (ne1Var != null) {
                    ne1Var.setAlpha((float) Math.pow(re1Var.r0, 4.0d));
                }
                le1Var.getEditText().invalidate();
                re1Var.invalidate();
                break;
            case 28:
                wn1 wn1Var = (wn1) obj;
                wn1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn1Var.g.a.invalidate();
                break;
            default:
                ((e93) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
