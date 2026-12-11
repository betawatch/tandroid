// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.p;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                AnimatorSet[] animatorSetArr = ((ce) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 5:
                cm0 cm0Var = (cm0) obj;
                AnimatorSet animatorSet2 = cm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    cm0Var.h = null;
                    break;
                }
                break;
            case 13:
                ((pj1) obj).n = null;
                break;
            case 14:
                hw1 hw1Var = (hw1) obj;
                AnimatorSet animatorSet3 = hw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    hw1Var.W0 = null;
                    break;
                }
                break;
            case 15:
                ((b32) obj).p2 = null;
                break;
            case 16:
                ((cb2) obj).h = null;
                break;
            case 17:
                this.b = true;
                break;
            case 23:
                ((wp2) obj).y = null;
                break;
            case 24:
                ((gw2) obj).x = null;
                break;
            case 25:
                zy2 zy2Var = (zy2) obj;
                AnimatorSet animatorSet4 = zy2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    zy2Var.T = null;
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
        View m;
        lj1 lj1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                c8 c8Var = (c8) obj;
                f = this.b ? 1.0f : 0.0f;
                c8Var.setTextColor(vo2.f(f, -1, -9194260));
                c8Var.setIconColor(vo2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((ce) obj).G;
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
                oVar.a1 = f;
                oVar.r0.setTranslationY(((1.0f - f) * am.M(51.0f)) + oVar.q0);
                if (!z2) {
                    oVar.r0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((j30) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                ld0 ld0Var = (ld0) obj;
                if (!this.b) {
                    ld0Var.setVisibility(4);
                    hl4 hl4Var = ((bd0) ld0Var).H;
                    if (hl4Var.a) {
                        hl4Var.a = false;
                        if (((bd0) hl4Var.d).getParent() != null) {
                            ((WindowManager) hl4Var.c).removeView((bd0) hl4Var.d);
                        }
                        bd0 bd0Var = (bd0) hl4Var.d;
                        bd0Var.F = true;
                        id0 id0Var = bd0Var.E;
                        if (id0Var != null) {
                            if (id0Var.g) {
                                id0Var.g = false;
                                id0Var.b.n(id0Var.a, id0Var.e);
                            }
                            bd0Var.E = null;
                        }
                        hl4Var.d = null;
                        ((ViewGroup) hl4Var.b).requestDisallowInterceptTouchEvent(false);
                        hl4Var.b = null;
                        hl4Var.c = null;
                        break;
                    }
                }
                break;
            case 5:
                cm0 cm0Var = (cm0) obj;
                AnimatorSet animatorSet2 = cm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        cm0Var.c.setVisibility(4);
                        break;
                    } else {
                        cm0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                ts0 ts0Var = (ts0) obj;
                boolean z3 = this.b;
                ts0Var.x = z3 ? 1.0f : 0.0f;
                ts0Var.r.setTranslationY(am.M(z3 ? 0.0f : -42.0f));
                ts0Var.n.setTranslationY(am.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                ps0 ps0Var = (ps0) obj;
                uhc uhcVar = ps0Var.h;
                hs0 hs0Var = ps0Var.f;
                ks0 ks0Var = ps0Var.w;
                ps0Var.b = false;
                boolean z4 = this.b;
                if (z4) {
                    int i = ps0Var.e;
                    ps0Var.d = i;
                    ps0Var.a0.E = i;
                    uma.E(i);
                }
                int b2 = ks0Var.b();
                if (z4) {
                    uhcVar.x1(ps0Var.d);
                    hs0Var.c0();
                    if (ks0Var.b() == b2) {
                        am.Y3(hs0Var);
                    } else {
                        ks0Var.f();
                    }
                }
                ps0Var.r.setVisibility(8);
                int i2 = ps0Var.T;
                if (i2 >= 0) {
                    if (z4 && (m = ps0Var.s.m(i2)) != null) {
                        ps0Var.U = m.getTop();
                    }
                    uhcVar.g1(ps0Var.T, (-hs0Var.getPaddingTop()) + ps0Var.U);
                }
                super.onAnimationEnd(animator);
                break;
            case 8:
                fy0 fy0Var = (fy0) obj;
                fy0Var.S0 = this.b ? 1.0f : 0.0f;
                fy0Var.i();
                break;
            case 9:
                e61 e61Var = (e61) obj;
                if (animator == e61Var.g) {
                    e61Var.g = null;
                    e61Var.j = this.b ? 1.0f : 0.0f;
                    e61Var.b();
                    break;
                }
                break;
            case 10:
                l61 l61Var = (l61) obj;
                l61Var.Q = this.b ? 1.0f : 0.0f;
                l61Var.invalidate();
                break;
            case 11:
                ad1 ad1Var = (ad1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    ad1Var.r.setVisibility(8);
                    wc1 wc1Var = ad1Var.N;
                    if (wc1Var != null) {
                        wc1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    ad1Var.f.getEditText().setAllowDrawCursor(true);
                }
                ad1Var.c(z5);
                break;
            case 12:
                ((ag1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 13:
                pj1 pj1Var = (pj1) obj;
                if (pj1Var.n != null && (lj1Var = pj1Var.h) != null) {
                    if (this.b) {
                        lj1Var.setVisibility(4);
                    } else {
                        pj1Var.r.setVisibility(4);
                    }
                    pj1Var.n = null;
                    break;
                }
                break;
            case 14:
                hw1 hw1Var = (hw1) obj;
                AnimatorSet animatorSet3 = hw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        hw1Var.J0.setVisibility(4);
                        break;
                    } else {
                        (hw1Var.F0 ? hw1Var.G0 : hw1Var.E0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                b32 b32Var = (b32) obj;
                if (b32Var.p2 != null && this.b && b32Var.b2) {
                    p22 p22Var = b32Var.H1;
                    if (p22Var == null || p22Var.X()) {
                        b32Var.B2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 16:
                cb2 cb2Var = (cb2) obj;
                if (cb2Var.h != null && (radialProgressView = cb2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        cb2Var.f.setVisibility(4);
                    }
                    cb2Var.h = null;
                    break;
                }
                break;
            case 17:
                vb2 vb2Var = (vb2) obj;
                if (!this.b) {
                    lf0 lf0Var = vb2Var.h;
                    vb2Var.h = vb2Var.n;
                    vb2Var.n = lf0Var;
                    lf0Var.setVisibility(8);
                    vb2Var.n.setAlpha(0.0f);
                    vb2Var.h.setVisibility(0);
                    vb2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 18:
                td2 td2Var = (td2) obj;
                ae2 ae2Var = td2Var.xb;
                int b3 = ae2Var.b();
                int i3 = td2Var.Fb;
                if (i3 == b3) {
                    td2Var.Ib = false;
                    ae2Var.b2 = i3;
                    break;
                } else {
                    td2Var.D0(i3, b3, this.b);
                    break;
                }
            case 19:
                boolean z6 = this.b;
                rf2 rf2Var = (rf2) obj;
                if (animator == rf2Var.e) {
                    f = z6 ? 1.0f : 0.0f;
                    rf2Var.d = f;
                    rf2Var.setShown(f);
                    if (!z6) {
                        rf2Var.setVisibility(8);
                    }
                    rf2Var.a(true);
                    break;
                }
                break;
            case 20:
                mg2 mg2Var = (mg2) obj;
                mg2Var.V1 = this.b ? 1.0f : 0.0f;
                mg2Var.y1.setTranslationY((-am.M(7.0f)) * mg2Var.V1);
                break;
            case 21:
                en2 en2Var = (en2) obj;
                dx dxVar = en2Var.a;
                boolean z7 = this.b;
                en2Var.d = z7 ? 1.0f : 0.0f;
                dxVar.invalidate();
                dxVar.setVisibility(z7 ? 0 : 8);
                break;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    break;
                }
                break;
            case 23:
                wp2 wp2Var = (wp2) obj;
                if (wp2Var.y != null && (radialProgressView2 = wp2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        wp2Var.w.setVisibility(4);
                    }
                    wp2Var.y = null;
                    break;
                }
                break;
            case 24:
                gw2 gw2Var = (gw2) obj;
                if (gw2Var.x != null && (radialProgressView3 = gw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        gw2Var.w.setVisibility(4);
                    }
                    gw2Var.x = null;
                    break;
                }
                break;
            case 25:
                zy2 zy2Var = (zy2) obj;
                AnimatorSet animatorSet4 = zy2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    zy2Var.T = null;
                    if (!this.b) {
                        zy2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 26:
                if (this.b) {
                    ((i63) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 27:
                l73 l73Var = (l73) obj;
                ec9 ec9Var = l73Var.n;
                l73Var.k();
                l73Var.l();
                boolean z8 = this.b;
                l73Var.a(z8);
                l73Var.m.invalidateOutline();
                l73Var.j = z8 ? 1.0f : 0.0f;
                if (z8) {
                    l73Var.k = true;
                    l73Var.a.invalidate();
                }
                ec9Var.setCustomEmojiEnterProgress(Utilities.i(l73Var.j, 1.0f, 0.0f));
                if (!z8) {
                    ec9Var.setImportantForAccessibility(0);
                    ec9Var.setSkipDraw(false);
                    l73Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = l73Var.z;
                    ec9Var.setCustomEmojiReactionsBackground((b4 == 4 || b4 == 5) ? false : true);
                }
                l73Var.D = false;
                break;
            case 28:
                yi3 yi3Var = (yi3) obj;
                yi3Var.e0 = this.b ? 1.0f : 0.0f;
                yi3Var.b();
                break;
            default:
                f14 f14Var = (f14) obj;
                i14 i14Var = f14Var.O;
                if (i14Var.U && !f14Var.h) {
                    if (!this.b && !f14Var.n) {
                        f14Var.setBackground(null);
                        break;
                    } else if (f14Var.getBackground() == null) {
                        f14Var.setBackground(jwb.Y(i14Var.k(), 8, 8));
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 28:
                super.onAnimationStart(animator);
                try {
                    ((yi3) this.c).performHapticFeedback(3);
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

    public a8(vb2 vb2Var) {
        this.a = (byte) 17;
        this.c = vb2Var;
    }
}
