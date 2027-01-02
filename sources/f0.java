// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                c8Var.setTextColor(im2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(im2.f(floatValue, -1, -9194260));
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
                    float A = (int) vd4.A(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof k82)) {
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
                ((xjf) obj).a(f);
                break;
            case 7:
                wo woVar = (wo) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                woVar.q = floatValue4;
                q33 q33Var = woVar.x;
                if (q33Var != null) {
                    floatValue4 = q33Var.getInterpolation(floatValue4);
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
                hxVar.d.setTextColor(im2.f(floatValue5, -16777216, -1));
                hxVar.e.setTextColor(im2.f(floatValue5, -16777216, -1));
                hxVar.f.setTextColor(im2.f(floatValue5, -16777216, -1));
                break;
            case 10:
                fz fzVar = (fz) obj;
                fzVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                fzVar.invalidate();
                break;
            case 11:
                ((pz) obj).invalidate();
                break;
            case 12:
                d40 d40Var = (d40) obj;
                d40Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                d40Var.E1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 13:
                nd0 nd0Var = (nd0) obj;
                float W1 = pm.W1(valueAnimator.getAnimatedFraction(), nd0Var.n);
                int i2 = (int) (255.0f * W1);
                nd0Var.f.setAlpha(i2);
                nd0Var.h.setAlpha(i2);
                nd0Var.r.setAlpha((int) (66.0f * W1));
                nd0Var.s.setAlpha((int) (85.0f * W1));
                nd0Var.w.setAlpha(i2);
                nd0Var.K = W1;
                nd0Var.invalidate();
                break;
            case 14:
                be0 be0Var = (be0) obj;
                be0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                be0Var.d();
                break;
            case 15:
                vi0 vi0Var = (vi0) obj;
                vi0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vi0Var.invalidateSelf();
                break;
            case 16:
                on0 on0Var = (on0) obj;
                on0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on0Var.b.invalidate();
                break;
            case 17:
                do0 do0Var = (do0) obj;
                do0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                do0Var.invalidate();
                break;
            case 18:
                hq0 hq0Var = (hq0) obj;
                hq0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hq0Var.a.run();
                break;
            case 19:
                rs0 rs0Var = (rs0) obj;
                rs0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rs0Var.r.setTranslationY(pm.Y1(rs0Var.x, -pm.M(42.0f), 0));
                rs0Var.n.setTranslationY(pm.Y1(rs0Var.x, 0, pm.M(42.0f)));
                break;
            case 20:
                ((ws0) obj).v0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 21:
                vm vmVar = (vm) obj;
                ((id0) vmVar.R1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vmVar.invalidate();
                break;
            case 22:
                yy0 yy0Var = (yy0) obj;
                yy0Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = yy0Var.M.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                yy0Var.invalidate();
                break;
            case 23:
                gz0 gz0Var = (gz0) obj;
                gz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gz0Var.b.invalidate();
                break;
            case 24:
                u51 u51Var = (u51) obj;
                u51Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u51Var.b();
                break;
            case 25:
                k91 k91Var = (k91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < k91Var.b.getChildCount()) {
                    h91 h91Var = (h91) k91Var.b.getChildAt(i);
                    int i3 = h91.H;
                    h91Var.b(floatValue6);
                    i++;
                }
                break;
            case 26:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 27:
                kc1 kc1Var = (kc1) obj;
                kc1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fc1 fc1Var = kc1Var.f;
                fc1Var.getEditText().setTranslationX(pm.Y1(kc1Var.r0, kc1Var.getEditTextLeft() + pm.M(-26.0f), pm.M(2.0f)));
                FrameLayout frameLayout = kc1Var.s;
                frameLayout.setTranslationX(pm.Y1(kc1Var.r0, -pm.M(8.0f), pm.M(2.0f)));
                frameLayout.setTranslationY(pm.Y1(kc1Var.r0, -pm.M(8.0f), 0));
                fc1Var.getEmojiButton().setAlpha(kc1Var.r0);
                kc1Var.r.setAlpha((float) Math.pow(kc1Var.r0, 16.0d));
                kc1Var.u(kc1Var.r0);
                gc1 gc1Var = kc1Var.Q;
                if (gc1Var != null) {
                    gc1Var.setAlpha((float) Math.pow(kc1Var.r0, 4.0d));
                }
                fc1Var.getEditText().invalidate();
                kc1Var.invalidate();
                break;
            case 28:
                il1 il1Var = (il1) obj;
                il1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                il1Var.g.a.invalidate();
                break;
            default:
                ((k33) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
