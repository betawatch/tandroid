// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import android.view.WindowManager;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.q;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                AnimatorSet[] animatorSetArr = ((ef) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 5:
                tn0 tn0Var = (tn0) obj;
                AnimatorSet animatorSet2 = tn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    tn0Var.h = null;
                    break;
                }
                break;
            case 12:
                ((ll1) obj).n = null;
                break;
            case 13:
                yx1 yx1Var = (yx1) obj;
                AnimatorSet animatorSet3 = yx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yx1Var.a1 = null;
                    break;
                }
                break;
            case 14:
                ((a52) obj).s2 = null;
                break;
            case 15:
                ((jd2) obj).h = null;
                break;
            case 16:
                this.b = true;
                break;
            case 22:
                ((qs2) obj).y = null;
                break;
            case 23:
                ((bz2) obj).x = null;
                break;
            case 24:
                t13 t13Var = (t13) obj;
                AnimatorSet animatorSet4 = t13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    t13Var.W = null;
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
        hl1 hl1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                c8 c8Var = (c8) obj;
                f = this.b ? 1.0f : 0.0f;
                c8Var.setTextColor(or2.f(f, -1, -9194260));
                c8Var.setIconColor(or2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((ef) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 2:
                o oVar = (o) obj;
                boolean z2 = this.b;
                f = z2 ? 1.0f : 0.0f;
                oVar.d1 = f;
                oVar.u0.setTranslationY(((1.0f - f) * cn.M(51.0f)) + oVar.t0);
                if (!z2) {
                    oVar.u0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((u40) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                xe0 xe0Var = (xe0) obj;
                if (!this.b) {
                    xe0Var.setVisibility(4);
                    vq4 vq4Var = ((ne0) xe0Var).K;
                    if (vq4Var.a) {
                        vq4Var.a = false;
                        if (((ne0) vq4Var.d).getParent() != null) {
                            ((WindowManager) vq4Var.c).removeView((ne0) vq4Var.d);
                        }
                        ne0 ne0Var = (ne0) vq4Var.d;
                        ne0Var.I = true;
                        ue0 ue0Var = ne0Var.H;
                        if (ue0Var != null) {
                            if (ue0Var.g) {
                                ue0Var.g = false;
                                ue0Var.b.n(ue0Var.a, ue0Var.e);
                            }
                            ne0Var.H = null;
                        }
                        vq4Var.d = null;
                        ((ViewGroup) vq4Var.b).requestDisallowInterceptTouchEvent(false);
                        vq4Var.b = null;
                        vq4Var.c = null;
                        break;
                    }
                }
                break;
            case 5:
                tn0 tn0Var = (tn0) obj;
                AnimatorSet animatorSet2 = tn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        tn0Var.c.setVisibility(4);
                        break;
                    } else {
                        tn0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                hu0 hu0Var = (hu0) obj;
                boolean z3 = this.b;
                hu0Var.x = z3 ? 1.0f : 0.0f;
                hu0Var.r.setTranslationY(cn.M(z3 ? 0.0f : -42.0f));
                hu0Var.n.setTranslationY(cn.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                sz0 sz0Var = (sz0) obj;
                sz0Var.V0 = this.b ? 1.0f : 0.0f;
                sz0Var.h();
                break;
            case 8:
                v71 v71Var = (v71) obj;
                if (animator == v71Var.g) {
                    v71Var.g = null;
                    v71Var.j = this.b ? 1.0f : 0.0f;
                    v71Var.b();
                    break;
                }
                break;
            case 9:
                f81 f81Var = (f81) obj;
                f81Var.T = this.b ? 1.0f : 0.0f;
                f81Var.invalidate();
                break;
            case 10:
                te1 te1Var = (te1) obj;
                boolean z4 = this.b;
                if (!z4) {
                    te1Var.r.setVisibility(8);
                    pe1 pe1Var = te1Var.Q;
                    if (pe1Var != null) {
                        pe1Var.setVisibility(8);
                    }
                }
                if (z4) {
                    te1Var.f.getEditText().setAllowDrawCursor(true);
                }
                te1Var.c(z4);
                break;
            case 11:
                ((wh1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 12:
                ll1 ll1Var = (ll1) obj;
                if (ll1Var.n != null && (hl1Var = ll1Var.h) != null) {
                    if (this.b) {
                        hl1Var.setVisibility(4);
                    } else {
                        ll1Var.r.setVisibility(4);
                    }
                    ll1Var.n = null;
                    break;
                }
                break;
            case 13:
                yx1 yx1Var = (yx1) obj;
                AnimatorSet animatorSet3 = yx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        yx1Var.N0.setVisibility(4);
                        break;
                    } else {
                        (yx1Var.J0 ? yx1Var.K0 : yx1Var.I0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 14:
                a52 a52Var = (a52) obj;
                if (a52Var.s2 != null && this.b && a52Var.e2) {
                    o42 o42Var = a52Var.K1;
                    if (o42Var == null || o42Var.X()) {
                        a52Var.E2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                jd2 jd2Var = (jd2) obj;
                if (jd2Var.h != null && (radialProgressView = jd2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        jd2Var.f.setVisibility(4);
                    }
                    jd2Var.h = null;
                    break;
                }
                break;
            case 16:
                de2 de2Var = (de2) obj;
                if (!this.b) {
                    yg0 yg0Var = de2Var.h;
                    de2Var.h = de2Var.n;
                    de2Var.n = yg0Var;
                    yg0Var.setVisibility(8);
                    de2Var.n.setAlpha(0.0f);
                    de2Var.h.setVisibility(0);
                    de2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 17:
                eg2 eg2Var = (eg2) obj;
                lg2 lg2Var = eg2Var.Hb;
                int b2 = lg2Var.b();
                int i = eg2Var.Pb;
                if (i == b2) {
                    eg2Var.Sb = false;
                    lg2Var.d2 = i;
                    break;
                } else {
                    eg2Var.C0(i, b2, this.b);
                    break;
                }
            case 18:
                boolean z5 = this.b;
                gi2 gi2Var = (gi2) obj;
                if (animator == gi2Var.e) {
                    f = z5 ? 1.0f : 0.0f;
                    gi2Var.d = f;
                    gi2Var.setShown(f);
                    if (!z5) {
                        gi2Var.setVisibility(8);
                    }
                    gi2Var.a(true);
                    break;
                }
                break;
            case 19:
                cj2 cj2Var = (cj2) obj;
                cj2Var.Y1 = this.b ? 1.0f : 0.0f;
                cj2Var.B1.setTranslationY((-cn.M(7.0f)) * cj2Var.Y1);
                break;
            case 20:
                vp2 vp2Var = (vp2) obj;
                hy hyVar = vp2Var.a;
                boolean z6 = this.b;
                vp2Var.d = z6 ? 1.0f : 0.0f;
                hyVar.invalidate();
                hyVar.setVisibility(z6 ? 0 : 8);
                break;
            case 21:
                if (!this.b) {
                    ((q) obj).L.setVisibility(8);
                    break;
                }
                break;
            case 22:
                qs2 qs2Var = (qs2) obj;
                if (qs2Var.y != null && (radialProgressView2 = qs2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        qs2Var.w.setVisibility(4);
                    }
                    qs2Var.y = null;
                    break;
                }
                break;
            case 23:
                bz2 bz2Var = (bz2) obj;
                if (bz2Var.x != null && (radialProgressView3 = bz2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        bz2Var.w.setVisibility(4);
                    }
                    bz2Var.x = null;
                    break;
                }
                break;
            case 24:
                t13 t13Var = (t13) obj;
                AnimatorSet animatorSet4 = t13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    t13Var.W = null;
                    if (!this.b) {
                        t13Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 25:
                if (this.b) {
                    ((d93) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 26:
                ga3 ga3Var = (ga3) obj;
                bm9 bm9Var = ga3Var.n;
                ga3Var.k();
                ga3Var.l();
                boolean z7 = this.b;
                ga3Var.a(z7);
                ga3Var.m.invalidateOutline();
                ga3Var.j = z7 ? 1.0f : 0.0f;
                if (z7) {
                    ga3Var.k = true;
                    ga3Var.a.invalidate();
                }
                bm9Var.setCustomEmojiEnterProgress(Utilities.i(ga3Var.j, 1.0f, 0.0f));
                if (!z7) {
                    bm9Var.setImportantForAccessibility(0);
                    bm9Var.setSkipDraw(false);
                    ga3Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = ga3Var.z;
                    bm9Var.setCustomEmojiReactionsBackground((b3 == 4 || b3 == 5) ? false : true);
                }
                ga3Var.D = false;
                break;
            case 27:
                en3 en3Var = (en3) obj;
                en3Var.h0 = this.b ? 1.0f : 0.0f;
                en3Var.b();
                break;
            case 28:
                x54 x54Var = (x54) obj;
                a64 a64Var = x54Var.R;
                if (a64Var.a0 && !x54Var.h) {
                    if (!this.b && !x54Var.n) {
                        x54Var.setBackground(null);
                        break;
                    } else if (x54Var.getBackground() == null) {
                        x54Var.setBackground(l8c.W(a64Var.k(), 8, 8));
                        break;
                    }
                }
                break;
            default:
                ao4 ao4Var = (ao4) obj;
                ao4Var.s = this.b ? 1.0f : 0.0f;
                ao4Var.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((en3) this.c).performHapticFeedback(3);
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a8(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public a8(de2 de2Var) {
        this.a = (byte) 16;
        this.c = de2Var;
    }
}
