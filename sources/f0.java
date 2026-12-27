// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                c8Var.setTextColor(fr2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(fr2.f(floatValue, -1, -9194260));
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
                    if (!(childAt instanceof l8)) {
                        float s = an.s(floatValue2, actionBarPopupWindow$ActionBarPopupWindowLayout.w ? (itemsCount - 1) - i : i, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * an.M(-6.0f));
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
                    float z = (int) jl4.z(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof ic2)) {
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
                ((ege) obj).a(f);
                break;
            case 7:
                hp hpVar = (hp) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hpVar.q = floatValue4;
                c93 c93Var = hpVar.x;
                if (c93Var != null) {
                    floatValue4 = c93Var.getInterpolation(floatValue4);
                }
                hpVar.r = floatValue4;
                hpVar.invalidateSelf();
                Runnable runnable = hpVar.c0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 8:
                ((nt) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                zx zxVar = (zx) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zxVar.d.setTextColor(fr2.f(floatValue5, -16777216, -1));
                zxVar.e.setTextColor(fr2.f(floatValue5, -16777216, -1));
                zxVar.f.setTextColor(fr2.f(floatValue5, -16777216, -1));
                break;
            case 10:
                zz zzVar = (zz) obj;
                zzVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                zzVar.invalidate();
                break;
            case 11:
                ((j00) obj).invalidate();
                break;
            case 12:
                y40 y40Var = (y40) obj;
                y40Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                y40Var.E1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 13:
                ke0 ke0Var = (ke0) obj;
                float W1 = an.W1(valueAnimator.getAnimatedFraction(), ke0Var.n);
                int i2 = (int) (255.0f * W1);
                ke0Var.f.setAlpha(i2);
                ke0Var.h.setAlpha(i2);
                ke0Var.r.setAlpha((int) (66.0f * W1));
                ke0Var.s.setAlpha((int) (85.0f * W1));
                ke0Var.w.setAlpha(i2);
                ke0Var.K = W1;
                ke0Var.invalidate();
                break;
            case 14:
                af0 af0Var = (af0) obj;
                af0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                af0Var.d();
                break;
            case 15:
                vj0 vj0Var = (vj0) obj;
                vj0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vj0Var.invalidateSelf();
                break;
            case 16:
                to0 to0Var = (to0) obj;
                to0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                to0Var.b.invalidate();
                break;
            case 17:
                ip0 ip0Var = (ip0) obj;
                ip0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ip0Var.invalidate();
                break;
            case 18:
                qr0 qr0Var = (qr0) obj;
                qr0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qr0Var.a.run();
                break;
            case 19:
                cu0 cu0Var = (cu0) obj;
                cu0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cu0Var.r.setTranslationY(an.Y1(cu0Var.x, -an.M(42.0f), 0));
                cu0Var.n.setTranslationY(an.Y1(cu0Var.x, 0, an.M(42.0f)));
                break;
            case 20:
                ((iu0) obj).v0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 21:
                gn gnVar = (gn) obj;
                ((ee0) gnVar.R1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                gnVar.invalidate();
                break;
            case 22:
                p01 p01Var = (p01) obj;
                p01Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = p01Var.M.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                p01Var.invalidate();
                break;
            case 23:
                w01 w01Var = (w01) obj;
                w01Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w01Var.b.invalidate();
                break;
            case 24:
                o71 o71Var = (o71) obj;
                o71Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o71Var.b();
                break;
            case 25:
                hb1 hb1Var = (hb1) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < hb1Var.b.getChildCount()) {
                    eb1 eb1Var = (eb1) hb1Var.b.getChildAt(i);
                    int i3 = eb1.H;
                    eb1Var.b(floatValue6);
                    i++;
                }
                break;
            case 26:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 27:
                me1 me1Var = (me1) obj;
                me1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ge1 ge1Var = me1Var.f;
                ge1Var.getEditText().setTranslationX(an.Y1(me1Var.r0, me1Var.getEditTextLeft() + an.M(-26.0f), an.M(2.0f)));
                FrameLayout frameLayout = me1Var.s;
                frameLayout.setTranslationX(an.Y1(me1Var.r0, -an.M(8.0f), an.M(2.0f)));
                frameLayout.setTranslationY(an.Y1(me1Var.r0, -an.M(8.0f), 0));
                ge1Var.getEmojiButton().setAlpha(me1Var.r0);
                me1Var.r.setAlpha((float) Math.pow(me1Var.r0, 16.0d));
                me1Var.u(me1Var.r0);
                ie1 ie1Var = me1Var.Q;
                if (ie1Var != null) {
                    ie1Var.setAlpha((float) Math.pow(me1Var.r0, 4.0d));
                }
                ge1Var.getEditText().invalidate();
                me1Var.invalidate();
                break;
            case 28:
                rn1 rn1Var = (rn1) obj;
                rn1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rn1Var.g.a.invalidate();
                break;
            default:
                ((w83) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
