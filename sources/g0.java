// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
                a8Var.setTextColor(yn2.f(floatValue, -1, -9194260));
                a8Var.setIconColor(yn2.f(floatValue, -1, -9194260));
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof j8)) {
                        float s = gl.s(floatValue2, actionBarPopupWindow$ActionBarPopupWindowLayout.w ? (itemsCount - 1) - i : i, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * gl.M(-6.0f));
                        childAt.setAlpha(s * (childAt.isEnabled() ? 1.0f : 0.5f));
                    }
                    i++;
                }
                break;
            case 4:
                gb gbVar = (gb) obj;
                if (!gbVar.e) {
                    float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (gbVar.r) {
                        floatValue3 = 1.0f - floatValue3;
                    }
                    float A = (int) nf4.A(1.0f, floatValue3, gbVar.q, gbVar.p * floatValue3);
                    if (!(gbVar instanceof q92)) {
                        gbVar.a.setTranslationY(A);
                    }
                    gbVar.e(-A, floatValue3, gbVar.s);
                    break;
                }
                break;
            case 5:
                gn gnVar = (gn) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gnVar.q = floatValue4;
                q53 q53Var = gnVar.x;
                if (q53Var != null) {
                    floatValue4 = q53Var.getInterpolation(floatValue4);
                }
                gnVar.r = floatValue4;
                gnVar.invalidateSelf();
                Runnable runnable = gnVar.c0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                ((mr) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                bw bwVar = (bw) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bwVar.d.setTextColor(yn2.f(floatValue5, -16777216, -1));
                bwVar.e.setTextColor(yn2.f(floatValue5, -16777216, -1));
                bwVar.f.setTextColor(yn2.f(floatValue5, -16777216, -1));
                break;
            case 8:
                wx wxVar = (wx) obj;
                wxVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                wxVar.invalidate();
                break;
            case 9:
                ((gy) obj).invalidate();
                break;
            case 10:
                s20 s20Var = (s20) obj;
                s20Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                s20Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 11:
                ((yb0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                cc0 cc0Var = (cc0) obj;
                float T1 = gl.T1(valueAnimator.getAnimatedFraction(), cc0Var.n);
                int i2 = (int) (255.0f * T1);
                cc0Var.f.setAlpha(i2);
                cc0Var.h.setAlpha(i2);
                cc0Var.r.setAlpha((int) (66.0f * T1));
                cc0Var.s.setAlpha((int) (85.0f * T1));
                cc0Var.w.setAlpha(i2);
                cc0Var.H = T1;
                cc0Var.invalidate();
                break;
            case 13:
                sc0 sc0Var = (sc0) obj;
                sc0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sc0Var.d();
                break;
            case 14:
                nh0 nh0Var = (nh0) obj;
                nh0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh0Var.invalidateSelf();
                break;
            case 15:
                im0 im0Var = (im0) obj;
                im0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im0Var.b.invalidate();
                break;
            case 16:
                xm0 xm0Var = (xm0) obj;
                xm0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xm0Var.invalidate();
                break;
            case 17:
                hp0 hp0Var = (hp0) obj;
                hp0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hp0Var.a.run();
                break;
            case 18:
                vr0 vr0Var = (vr0) obj;
                vr0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vr0Var.r.setTranslationY(gl.V1(vr0Var.x, -gl.M(42.0f), 0));
                vr0Var.n.setTranslationY(gl.V1(vr0Var.x, 0, gl.M(42.0f)));
                break;
            case 19:
                ((cs0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                ml mlVar = (ml) obj;
                ((wb0) mlVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                mlVar.invalidate();
                break;
            case 21:
                ky0 ky0Var = (ky0) obj;
                ky0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = ky0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                ky0Var.invalidate();
                break;
            case 22:
                ry0 ry0Var = (ry0) obj;
                ry0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ry0Var.b.invalidate();
                break;
            case 23:
                h51 h51Var = (h51) obj;
                h51Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h51Var.b();
                break;
            case 24:
                x81 x81Var = (x81) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < x81Var.b.getChildCount()) {
                    u81 u81Var = (u81) x81Var.b.getChildAt(i);
                    int i3 = u81.E;
                    u81Var.b(floatValue6);
                    i++;
                }
                break;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 26:
                dc1 dc1Var = (dc1) obj;
                dc1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xb1 xb1Var = dc1Var.f;
                xb1Var.getEditText().setTranslationX(gl.V1(dc1Var.o0, dc1Var.getEditTextLeft() + gl.M(-26.0f), gl.M(2.0f)));
                FrameLayout frameLayout = dc1Var.s;
                frameLayout.setTranslationX(gl.V1(dc1Var.o0, -gl.M(8.0f), gl.M(2.0f)));
                frameLayout.setTranslationY(gl.V1(dc1Var.o0, -gl.M(8.0f), 0));
                xb1Var.getEmojiButton().setAlpha(dc1Var.o0);
                dc1Var.r.setAlpha((float) Math.pow(dc1Var.o0, 16.0d));
                dc1Var.u(dc1Var.o0);
                zb1 zb1Var = dc1Var.N;
                if (zb1Var != null) {
                    zb1Var.setAlpha((float) Math.pow(dc1Var.o0, 4.0d));
                }
                xb1Var.getEditText().invalidate();
                dc1Var.invalidate();
                break;
            case 27:
                ui1 ui1Var = (ui1) obj;
                ui1Var.b.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ui1Var.b.invalidateSelf();
                break;
            case 28:
                gl1 gl1Var = (gl1) obj;
                gl1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gl1Var.g.a.invalidate();
                break;
            default:
                ((k53) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
