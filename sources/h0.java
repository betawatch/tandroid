// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class h0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.N = null;
                actionBarOverlayLayout.w = false;
                break;
            case 14:
                hz hzVar = (hz) obj;
                AnimatorSet animatorSet = hzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    hzVar.y = null;
                    hzVar.E = (byte) 0;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i0 i0Var = (i0) obj;
                i0Var.O = null;
                i0Var.M = i0Var.N;
                i0Var.requestLayout();
                break;
            case 1:
                t1 t1Var = (t1) obj;
                ((h29) t1Var).f0.e.c.r = false;
                FrameLayout frameLayout = t1Var.K;
                if (frameLayout.getBackground() == null) {
                    frameLayout.setBackground(t1Var.L);
                    break;
                }
                break;
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.N = null;
                actionBarOverlayLayout.w = false;
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                actionBarPopupWindow$ActionBarPopupWindowLayout.n = false;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof l8)) {
                        childAt.setTranslationY(0.0f);
                        childAt.setAlpha(childAt.isEnabled() ? 1.0f : 0.5f);
                    }
                }
                break;
            case 4:
                ((qy2) obj).run();
                break;
            case 5:
                kb kbVar = (kb) obj;
                if (!kbVar.e) {
                    kbVar.j();
                    break;
                }
                break;
            case 6:
                HashMap hashMap = bm.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    break;
                }
                break;
            case 7:
                qn qnVar = (qn) obj;
                qnVar.d = null;
                qnVar.b.clear();
                break;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                break;
            case 9:
                super.onAnimationEnd(animator);
                io ioVar = (io) obj;
                ioVar.b();
                ioVar.o = null;
                ioVar.j = 0.0f;
                ioVar.m = 0.0f;
                ioVar.l = 0.0f;
                ioVar.k = 0.0f;
                ioVar.r = 0.0f;
                ioVar.q = 0.0f;
                ioVar.invalidateSelf();
                Runnable runnable = ioVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                ioVar.t = null;
                CharSequence charSequence = ioVar.u;
                if (charSequence != null) {
                    ioVar.t(charSequence, true, ioVar.v);
                    ioVar.u = null;
                    ioVar.v = false;
                    break;
                } else {
                    zn znVar = ioVar.J;
                    if (znVar != null) {
                        znVar.run();
                        break;
                    }
                }
                break;
            case 10:
                dt dtVar = (dt) obj;
                Button button = dtVar.n;
                w69 w69Var = dtVar.f;
                if (button == w69Var) {
                    dtVar.e.setVisibility(4);
                    break;
                } else {
                    w69Var.setVisibility(4);
                    break;
                }
            case 11:
                super.onAnimationEnd(animator);
                cu cuVar = (cu) obj;
                if (cuVar != null) {
                    cuVar.run();
                    break;
                }
                break;
            case 12:
                o oVar = (o) obj;
                Runnable runnable2 = oVar.b0;
                if (runnable2 != null) {
                    runnable2.run();
                    oVar.b0 = null;
                    break;
                }
                break;
            case 13:
                px pxVar = (px) obj;
                pxVar.x = 1.0f;
                pxVar.A();
                pxVar.u();
                pxVar.r();
                pxVar.a.e();
                break;
            case 14:
                hz hzVar = (hz) obj;
                AnimatorSet animatorSet = hzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    hzVar.y = null;
                    hzVar.E = (byte) 0;
                    bm.g3(new c1(this, (byte) 28));
                }
                xw7.e().k(xw7.m1, 512);
                break;
            case 15:
                ez ezVar = (ez) obj;
                AnimatorSet animatorSet2 = ezVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ezVar.c = null;
                }
                xw7.e().k(xw7.m1, 512);
                break;
            case 16:
                mf0 mf0Var = (mf0) obj;
                mf0Var.setVisibility(8);
                mf0Var.setImageDrawable(null);
                mf0Var.setAlpha(1.0f);
                break;
            case 17:
                xc0 xc0Var = (xc0) ((kc0) obj).i1;
                xc0Var.f = false;
                xc0Var.e.setVisibility(8);
                break;
            case 18:
                ((bd0) obj).setVisibility(8);
                break;
            case 19:
                ed0 ed0Var = (ed0) obj;
                ed0Var.c = false;
                ed0Var.invalidate();
                break;
            case 20:
                rd0 rd0Var = (rd0) obj;
                if (rd0Var.f != null) {
                    rd0Var.e = 1.0f;
                    rd0Var.k();
                    if (rd0Var.g) {
                        rd0Var.g = false;
                        Runnable runnable3 = rd0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    rd0Var.d();
                }
                rd0Var.f = null;
                break;
            case 21:
                super.onAnimationEnd(animator);
                xg0 xg0Var = (xg0) obj;
                if (!xg0Var.j1) {
                    xg0Var.v0 = false;
                    xg0Var.u0.setVisibility(8);
                    xg0Var.invalidate();
                }
                xg0Var.g0 = false;
                break;
            case 22:
                tn0 tn0Var = (tn0) obj;
                tn0Var.b = 1.0f;
                tn0Var.invalidate();
                break;
            case 23:
                ((sp0) obj).i0.setVisibility(8);
                break;
            case 24:
                super.onAnimationEnd(animator);
                ((dq0) obj).x = null;
                break;
            case 25:
                hq0 hq0Var = (hq0) obj;
                hq0Var.setVisibility(8);
                hq0Var.a = null;
                break;
            case 26:
                ((vw0) obj).s.setVisibility(8);
                break;
            case 27:
                ((by0) obj).F.setVisibility(8);
                break;
            case 28:
                dz0 dz0Var = (dz0) obj;
                if (dz0Var.G == animator) {
                    dz0Var.H = dz0Var.I;
                    Iterator it = dz0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    break;
                }
                break;
            default:
                lz0 lz0Var = (lz0) obj;
                dz0 dz0Var2 = lz0Var.a;
                if (dz0Var2 != null) {
                    dz0Var2.b = true;
                    dz0Var2.invalidate();
                }
                lz0Var.W = lz0Var.V ? 1.0f : 0.0f;
                lz0Var.invalidate();
                if (!lz0Var.V) {
                    lz0Var.S.clear();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((h29) ((t1) obj)).f0.e.c.r = true;
                break;
            case 18:
                ((bd0) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
