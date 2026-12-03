// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                a8Var.setTextColor(lo2.f(floatValue, -1, -9194260));
                a8Var.setIconColor(lo2.f(floatValue, -1, -9194260));
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof j8)) {
                        float s = ol.s(floatValue2, actionBarPopupWindow$ActionBarPopupWindowLayout.w ? (itemsCount - 1) - i : i, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * ol.M(-6.0f));
                        childAt.setAlpha(s * (childAt.isEnabled() ? 1.0f : 0.5f));
                    }
                    i++;
                }
                break;
            case 4:
                hb hbVar = (hb) obj;
                if (!hbVar.e) {
                    float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (hbVar.r) {
                        floatValue3 = 1.0f - floatValue3;
                    }
                    float A = (int) jg4.A(1.0f, floatValue3, hbVar.q, hbVar.p * floatValue3);
                    if (!(hbVar instanceof da2)) {
                        hbVar.a.setTranslationY(A);
                    }
                    hbVar.e(-A, floatValue3, hbVar.s);
                    break;
                }
                break;
            case 5:
                tn tnVar = (tn) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tnVar.q = floatValue4;
                j63 j63Var = tnVar.x;
                if (j63Var != null) {
                    floatValue4 = j63Var.getInterpolation(floatValue4);
                }
                tnVar.r = floatValue4;
                tnVar.invalidateSelf();
                Runnable runnable = tnVar.c0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                ((zr) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                ow owVar = (ow) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                owVar.d.setTextColor(lo2.f(floatValue5, -16777216, -1));
                owVar.e.setTextColor(lo2.f(floatValue5, -16777216, -1));
                owVar.f.setTextColor(lo2.f(floatValue5, -16777216, -1));
                break;
            case 8:
                ky kyVar = (ky) obj;
                kyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                kyVar.invalidate();
                break;
            case 9:
                ((ty) obj).invalidate();
                break;
            case 10:
                f30 f30Var = (f30) obj;
                f30Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                f30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 11:
                ((lc0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                pc0 pc0Var = (pc0) obj;
                float T1 = ol.T1(valueAnimator.getAnimatedFraction(), pc0Var.n);
                int i2 = (int) (255.0f * T1);
                pc0Var.f.setAlpha(i2);
                pc0Var.h.setAlpha(i2);
                pc0Var.r.setAlpha((int) (66.0f * T1));
                pc0Var.s.setAlpha((int) (85.0f * T1));
                pc0Var.w.setAlpha(i2);
                pc0Var.H = T1;
                pc0Var.invalidate();
                break;
            case 13:
                fd0 fd0Var = (fd0) obj;
                fd0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd0Var.d();
                break;
            case 14:
                ai0 ai0Var = (ai0) obj;
                ai0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ai0Var.invalidateSelf();
                break;
            case 15:
                um0 um0Var = (um0) obj;
                um0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                um0Var.b.invalidate();
                break;
            case 16:
                jn0 jn0Var = (jn0) obj;
                jn0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jn0Var.invalidate();
                break;
            case 17:
                tp0 tp0Var = (tp0) obj;
                tp0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp0Var.a.run();
                break;
            case 18:
                hs0 hs0Var = (hs0) obj;
                hs0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hs0Var.r.setTranslationY(ol.V1(hs0Var.x, -ol.M(42.0f), 0));
                hs0Var.n.setTranslationY(ol.V1(hs0Var.x, 0, ol.M(42.0f)));
                break;
            case 19:
                ((os0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                ul ulVar = (ul) obj;
                ((jc0) ulVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ulVar.invalidate();
                break;
            case 21:
                wy0 wy0Var = (wy0) obj;
                wy0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = wy0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                wy0Var.invalidate();
                break;
            case 22:
                dz0 dz0Var = (dz0) obj;
                dz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dz0Var.b.invalidate();
                break;
            case 23:
                t51 t51Var = (t51) obj;
                t51Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t51Var.b();
                break;
            case 24:
                j91 j91Var = (j91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < j91Var.b.getChildCount()) {
                    g91 g91Var = (g91) j91Var.b.getChildAt(i);
                    int i3 = g91.E;
                    g91Var.b(floatValue6);
                    i++;
                }
                break;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                break;
            case 26:
                pc1 pc1Var = (pc1) obj;
                pc1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jc1 jc1Var = pc1Var.f;
                jc1Var.getEditText().setTranslationX(ol.V1(pc1Var.o0, pc1Var.getEditTextLeft() + ol.M(-26.0f), ol.M(2.0f)));
                FrameLayout frameLayout = pc1Var.s;
                frameLayout.setTranslationX(ol.V1(pc1Var.o0, -ol.M(8.0f), ol.M(2.0f)));
                frameLayout.setTranslationY(ol.V1(pc1Var.o0, -ol.M(8.0f), 0));
                jc1Var.getEmojiButton().setAlpha(pc1Var.o0);
                pc1Var.r.setAlpha((float) Math.pow(pc1Var.o0, 16.0d));
                pc1Var.u(pc1Var.o0);
                lc1 lc1Var = pc1Var.N;
                if (lc1Var != null) {
                    lc1Var.setAlpha((float) Math.pow(pc1Var.o0, 4.0d));
                }
                jc1Var.getEditText().invalidate();
                pc1Var.invalidate();
                break;
            case 27:
                hj1 hj1Var = (hj1) obj;
                hj1Var.b.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                hj1Var.b.invalidateSelf();
                break;
            case 28:
                tl1 tl1Var = (tl1) obj;
                tl1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl1Var.g.a.invalidate();
                break;
            default:
                ((d63) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
