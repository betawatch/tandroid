// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import android.view.WindowManager;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.q;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a8(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                AnimatorSet[] animatorSetArr = ((bf) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 5:
                nm0 nm0Var = (nm0) obj;
                AnimatorSet animatorSet2 = nm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    nm0Var.h = null;
                    break;
                }
                break;
            case 12:
                ((ej1) obj).n = null;
                break;
            case 13:
                wu1 wu1Var = (wu1) obj;
                AnimatorSet animatorSet3 = wu1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    wu1Var.a1 = null;
                    break;
                }
                break;
            case 14:
                ((s12) obj).s2 = null;
                break;
            case 15:
                ((u92) obj).h = null;
                break;
            case 16:
                this.b = true;
                break;
            case 22:
                ((go2) obj).y = null;
                break;
            case 23:
                ((nu2) obj).x = null;
                break;
            case 24:
                dx2 dx2Var = (dx2) obj;
                AnimatorSet animatorSet4 = dx2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    dx2Var.W = null;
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
        float f;
        aj1 aj1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                c8 c8Var = (c8) obj;
                f = this.b ? 1.0f : 0.0f;
                c8Var.setTextColor(en2.f(f, -1, -9194260));
                c8Var.setIconColor(en2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((bf) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 2:
                l lVar = (l) obj;
                boolean z2 = this.b;
                f = z2 ? 1.0f : 0.0f;
                lVar.d1 = f;
                lVar.u0.setTranslationY(((1.0f - f) * pm.M(51.0f)) + lVar.t0);
                if (!z2) {
                    lVar.u0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((y30) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                yd0 yd0Var = (yd0) obj;
                if (!this.b) {
                    yd0Var.setVisibility(4);
                    gk4 gk4Var = ((pd0) yd0Var).K;
                    if (gk4Var.b) {
                        gk4Var.b = false;
                        if (((pd0) gk4Var.e).getParent() != null) {
                            ((WindowManager) gk4Var.d).removeView((pd0) gk4Var.e);
                        }
                        pd0 pd0Var = (pd0) gk4Var.e;
                        pd0Var.I = true;
                        td0 td0Var = pd0Var.H;
                        if (td0Var != null) {
                            if (td0Var.g) {
                                td0Var.g = false;
                                td0Var.b.n(td0Var.a, td0Var.e);
                            }
                            pd0Var.H = null;
                        }
                        gk4Var.e = null;
                        ((ViewGroup) gk4Var.c).requestDisallowInterceptTouchEvent(false);
                        gk4Var.c = null;
                        gk4Var.d = null;
                        break;
                    }
                }
                break;
            case 5:
                nm0 nm0Var = (nm0) obj;
                AnimatorSet animatorSet2 = nm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        nm0Var.c.setVisibility(4);
                        break;
                    } else {
                        nm0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                us0 us0Var = (us0) obj;
                boolean z3 = this.b;
                us0Var.x = z3 ? 1.0f : 0.0f;
                us0Var.r.setTranslationY(pm.M(z3 ? 0.0f : -42.0f));
                us0Var.n.setTranslationY(pm.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                cy0 cy0Var = (cy0) obj;
                cy0Var.V0 = this.b ? 1.0f : 0.0f;
                cy0Var.h();
                break;
            case 8:
                a61 a61Var = (a61) obj;
                if (animator == a61Var.g) {
                    a61Var.g = null;
                    a61Var.j = this.b ? 1.0f : 0.0f;
                    a61Var.b();
                    break;
                }
                break;
            case 9:
                k61 k61Var = (k61) obj;
                k61Var.T = this.b ? 1.0f : 0.0f;
                k61Var.invalidate();
                break;
            case 10:
                qc1 qc1Var = (qc1) obj;
                boolean z4 = this.b;
                if (!z4) {
                    qc1Var.r.setVisibility(8);
                    mc1 mc1Var = qc1Var.Q;
                    if (mc1Var != null) {
                        mc1Var.setVisibility(8);
                    }
                }
                if (z4) {
                    qc1Var.f.getEditText().setAllowDrawCursor(true);
                }
                qc1Var.c(z4);
                break;
            case 11:
                ((uf1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 12:
                ej1 ej1Var = (ej1) obj;
                if (ej1Var.n != null && (aj1Var = ej1Var.h) != null) {
                    if (this.b) {
                        aj1Var.setVisibility(4);
                    } else {
                        ej1Var.r.setVisibility(4);
                    }
                    ej1Var.n = null;
                    break;
                }
                break;
            case 13:
                wu1 wu1Var = (wu1) obj;
                AnimatorSet animatorSet3 = wu1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        wu1Var.N0.setVisibility(4);
                        break;
                    } else {
                        (wu1Var.J0 ? wu1Var.K0 : wu1Var.I0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 14:
                s12 s12Var = (s12) obj;
                if (s12Var.s2 != null && this.b && s12Var.e2) {
                    g12 g12Var = s12Var.K1;
                    if (g12Var == null || g12Var.X()) {
                        s12Var.E2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                u92 u92Var = (u92) obj;
                if (u92Var.h != null && (radialProgressView = u92Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        u92Var.f.setVisibility(4);
                    }
                    u92Var.h = null;
                    break;
                }
                break;
            case 16:
                la2 la2Var = (la2) obj;
                if (!this.b) {
                    wf0 wf0Var = la2Var.h;
                    la2Var.h = la2Var.n;
                    la2Var.n = wf0Var;
                    wf0Var.setVisibility(8);
                    la2Var.n.setAlpha(0.0f);
                    la2Var.h.setVisibility(0);
                    la2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 17:
                hc2 hc2Var = (hc2) obj;
                nc2 nc2Var = hc2Var.Vb;
                int b2 = nc2Var.b();
                int i = hc2Var.dc;
                if (i == b2) {
                    hc2Var.gc = false;
                    nc2Var.d2 = i;
                    break;
                } else {
                    hc2Var.C0(i, b2, this.b);
                    break;
                }
            case 18:
                boolean z5 = this.b;
                fe2 fe2Var = (fe2) obj;
                if (animator == fe2Var.e) {
                    f = z5 ? 1.0f : 0.0f;
                    fe2Var.d = f;
                    fe2Var.setShown(f);
                    if (!z5) {
                        fe2Var.setVisibility(8);
                    }
                    fe2Var.a(true);
                    break;
                }
                break;
            case 19:
                we2 we2Var = (we2) obj;
                we2Var.Y1 = this.b ? 1.0f : 0.0f;
                we2Var.B1.setTranslationY((-pm.M(7.0f)) * we2Var.Y1);
                break;
            case 20:
                ml2 ml2Var = (ml2) obj;
                mx mxVar = ml2Var.a;
                boolean z6 = this.b;
                ml2Var.d = z6 ? 1.0f : 0.0f;
                mxVar.invalidate();
                mxVar.setVisibility(z6 ? 0 : 8);
                break;
            case 21:
                if (!this.b) {
                    ((q) obj).L.setVisibility(8);
                    break;
                }
                break;
            case 22:
                go2 go2Var = (go2) obj;
                if (go2Var.y != null && (radialProgressView2 = go2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        go2Var.w.setVisibility(4);
                    }
                    go2Var.y = null;
                    break;
                }
                break;
            case 23:
                nu2 nu2Var = (nu2) obj;
                if (nu2Var.x != null && (radialProgressView3 = nu2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        nu2Var.w.setVisibility(4);
                    }
                    nu2Var.x = null;
                    break;
                }
                break;
            case 24:
                dx2 dx2Var = (dx2) obj;
                AnimatorSet animatorSet4 = dx2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    dx2Var.W = null;
                    if (!this.b) {
                        dx2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 25:
                if (this.b) {
                    ((k43) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 26:
                n53 n53Var = (n53) obj;
                c99 c99Var = n53Var.n;
                n53Var.k();
                n53Var.l();
                boolean z7 = this.b;
                n53Var.a(z7);
                n53Var.m.invalidateOutline();
                n53Var.j = z7 ? 1.0f : 0.0f;
                if (z7) {
                    n53Var.k = true;
                    n53Var.a.invalidate();
                }
                c99Var.setCustomEmojiEnterProgress(Utilities.i(n53Var.j, 1.0f, 0.0f));
                if (!z7) {
                    c99Var.setImportantForAccessibility(0);
                    c99Var.setSkipDraw(false);
                    n53Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = n53Var.z;
                    c99Var.setCustomEmojiReactionsBackground((b3 == 4 || b3 == 5) ? false : true);
                }
                n53Var.D = false;
                break;
            case 27:
                ji3 ji3Var = (ji3) obj;
                ji3Var.h0 = this.b ? 1.0f : 0.0f;
                ji3Var.b();
                break;
            case 28:
                u04 u04Var = (u04) obj;
                x04 x04Var = u04Var.R;
                if (x04Var.a0 && !u04Var.h) {
                    if (!this.b && !u04Var.n) {
                        u04Var.setBackground(null);
                        break;
                    } else if (u04Var.getBackground() == null) {
                        u04Var.setBackground(ave.W(x04Var.k(), 8, 8));
                        break;
                    }
                }
                break;
            default:
                oh4 oh4Var = (oh4) obj;
                oh4Var.s = this.b ? 1.0f : 0.0f;
                oh4Var.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((ji3) this.c).performHapticFeedback(3);
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ a8(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public a8(la2 la2Var) {
        this.a = (byte) 16;
        this.c = la2Var;
    }
}
