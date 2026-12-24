// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                c8Var.setTextColor(or2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(or2.f(floatValue, -1, -9194260));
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
                    float z = (int) rl4.z(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof rc2)) {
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
                ((kyc) obj).a(f);
                break;
            case 7:
                jp jpVar = (jp) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jpVar.q = floatValue4;
                m93 m93Var = jpVar.x;
                if (m93Var != null) {
                    floatValue4 = m93Var.getInterpolation(floatValue4);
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
                cyVar.d.setTextColor(or2.f(floatValue5, -16777216, -1));
                cyVar.e.setTextColor(or2.f(floatValue5, -16777216, -1));
                cyVar.f.setTextColor(or2.f(floatValue5, -16777216, -1));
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
                xo0 xo0Var = (xo0) obj;
                xo0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xo0Var.b.invalidate();
                break;
            case 17:
                mp0 mp0Var = (mp0) obj;
                mp0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mp0Var.invalidate();
                break;
            case 18:
                vr0 vr0Var = (vr0) obj;
                vr0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vr0Var.a.run();
                break;
            case 19:
                hu0 hu0Var = (hu0) obj;
                hu0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hu0Var.r.setTranslationY(cn.Y1(hu0Var.x, -cn.M(42.0f), 0));
                hu0Var.n.setTranslationY(cn.Y1(hu0Var.x, 0, cn.M(42.0f)));
                break;
            case 20:
                ((nu0) obj).u0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 21:
                in inVar = (in) obj;
                ((ge0) inVar.R1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                inVar.invalidate();
                break;
            case 22:
                v01 v01Var = (v01) obj;
                v01Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = v01Var.M.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                v01Var.invalidate();
                break;
            case 23:
                c11 c11Var = (c11) obj;
                c11Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c11Var.b.invalidate();
                break;
            case 24:
                v71 v71Var = (v71) obj;
                v71Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v71Var.b();
                break;
            case 25:
                ob1 ob1Var = (ob1) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ob1Var.b.getChildCount()) {
                    lb1 lb1Var = (lb1) ob1Var.b.getChildAt(i);
                    int i3 = lb1.H;
                    lb1Var.b(floatValue6);
                    i++;
                }
                break;
            case 26:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 27:
                te1 te1Var = (te1) obj;
                te1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne1 ne1Var = te1Var.f;
                ne1Var.getEditText().setTranslationX(cn.Y1(te1Var.r0, te1Var.getEditTextLeft() + cn.M(-26.0f), cn.M(2.0f)));
                FrameLayout frameLayout = te1Var.s;
                frameLayout.setTranslationX(cn.Y1(te1Var.r0, -cn.M(8.0f), cn.M(2.0f)));
                frameLayout.setTranslationY(cn.Y1(te1Var.r0, -cn.M(8.0f), 0));
                ne1Var.getEmojiButton().setAlpha(te1Var.r0);
                te1Var.r.setAlpha((float) Math.pow(te1Var.r0, 16.0d));
                te1Var.u(te1Var.r0);
                pe1 pe1Var = te1Var.Q;
                if (pe1Var != null) {
                    pe1Var.setAlpha((float) Math.pow(te1Var.r0, 4.0d));
                }
                ne1Var.getEditText().invalidate();
                te1Var.invalidate();
                break;
            case 28:
                yn1 yn1Var = (yn1) obj;
                yn1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn1Var.g.a.invalidate();
                break;
            default:
                ((g93) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
