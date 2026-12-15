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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                AnimatorSet[] animatorSetArr = ((de) obj).G;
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
                ((sj1) obj).n = null;
                break;
            case 14:
                gw1 gw1Var = (gw1) obj;
                AnimatorSet animatorSet3 = gw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    gw1Var.W0 = null;
                    break;
                }
                break;
            case 15:
                ((b32) obj).p2 = null;
                break;
            case 16:
                ((fb2) obj).h = null;
                break;
            case 17:
                this.b = true;
                break;
            case 23:
                ((iq2) obj).y = null;
                break;
            case 24:
                ((tw2) obj).x = null;
                break;
            case 25:
                mz2 mz2Var = (mz2) obj;
                AnimatorSet animatorSet4 = mz2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    mz2Var.T = null;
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
        oj1 oj1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                c8 c8Var = (c8) obj;
                f = this.b ? 1.0f : 0.0f;
                c8Var.setTextColor(hp2.f(f, -1, -9194260));
                c8Var.setIconColor(hp2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((de) obj).G;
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
                oVar.r0.setTranslationY(((1.0f - f) * bm.M(51.0f)) + oVar.q0);
                if (!z2) {
                    oVar.r0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((j30) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                md0 md0Var = (md0) obj;
                if (!this.b) {
                    md0Var.setVisibility(4);
                    vl4 vl4Var = ((cd0) md0Var).H;
                    if (vl4Var.a) {
                        vl4Var.a = false;
                        if (((cd0) vl4Var.d).getParent() != null) {
                            ((WindowManager) vl4Var.c).removeView((cd0) vl4Var.d);
                        }
                        cd0 cd0Var = (cd0) vl4Var.d;
                        cd0Var.F = true;
                        jd0 jd0Var = cd0Var.E;
                        if (jd0Var != null) {
                            if (jd0Var.g) {
                                jd0Var.g = false;
                                jd0Var.b.n(jd0Var.a, jd0Var.e);
                            }
                            cd0Var.E = null;
                        }
                        vl4Var.d = null;
                        ((ViewGroup) vl4Var.b).requestDisallowInterceptTouchEvent(false);
                        vl4Var.b = null;
                        vl4Var.c = null;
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
                ts0Var.r.setTranslationY(bm.M(z3 ? 0.0f : -42.0f));
                ts0Var.n.setTranslationY(bm.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                ps0 ps0Var = (ps0) obj;
                ujc ujcVar = ps0Var.h;
                hs0 hs0Var = ps0Var.f;
                ks0 ks0Var = ps0Var.w;
                ps0Var.b = false;
                boolean z4 = this.b;
                if (z4) {
                    int i = ps0Var.e;
                    ps0Var.d = i;
                    ps0Var.a0.E = i;
                    goa.E(i);
                }
                int b2 = ks0Var.b();
                if (z4) {
                    ujcVar.x1(ps0Var.d);
                    hs0Var.d0();
                    if (ks0Var.b() == b2) {
                        bm.Y3(hs0Var);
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
                    ujcVar.g1(ps0Var.T, (-hs0Var.getPaddingTop()) + ps0Var.U);
                }
                super.onAnimationEnd(animator);
                break;
            case 8:
                fy0 fy0Var = (fy0) obj;
                fy0Var.S0 = this.b ? 1.0f : 0.0f;
                fy0Var.h();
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
                o61 o61Var = (o61) obj;
                o61Var.Q = this.b ? 1.0f : 0.0f;
                o61Var.invalidate();
                break;
            case 11:
                dd1 dd1Var = (dd1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    dd1Var.r.setVisibility(8);
                    zc1 zc1Var = dd1Var.N;
                    if (zc1Var != null) {
                        zc1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    dd1Var.f.getEditText().setAllowDrawCursor(true);
                }
                dd1Var.c(z5);
                break;
            case 12:
                ((eg1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 13:
                sj1 sj1Var = (sj1) obj;
                if (sj1Var.n != null && (oj1Var = sj1Var.h) != null) {
                    if (this.b) {
                        oj1Var.setVisibility(4);
                    } else {
                        sj1Var.r.setVisibility(4);
                    }
                    sj1Var.n = null;
                    break;
                }
                break;
            case 14:
                gw1 gw1Var = (gw1) obj;
                AnimatorSet animatorSet3 = gw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        gw1Var.J0.setVisibility(4);
                        break;
                    } else {
                        (gw1Var.F0 ? gw1Var.G0 : gw1Var.E0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                b32 b32Var = (b32) obj;
                if (b32Var.p2 != null && this.b && b32Var.b2) {
                    p22 p22Var = b32Var.H1;
                    if (p22Var == null || p22Var.Y()) {
                        b32Var.B2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 16:
                fb2 fb2Var = (fb2) obj;
                if (fb2Var.h != null && (radialProgressView = fb2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        fb2Var.f.setVisibility(4);
                    }
                    fb2Var.h = null;
                    break;
                }
                break;
            case 17:
                zb2 zb2Var = (zb2) obj;
                if (!this.b) {
                    mf0 mf0Var = zb2Var.h;
                    zb2Var.h = zb2Var.n;
                    zb2Var.n = mf0Var;
                    mf0Var.setVisibility(8);
                    zb2Var.n.setAlpha(0.0f);
                    zb2Var.h.setVisibility(0);
                    zb2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 18:
                yd2 yd2Var = (yd2) obj;
                fe2 fe2Var = yd2Var.Ab;
                int b3 = fe2Var.b();
                int i3 = yd2Var.Ib;
                if (i3 == b3) {
                    yd2Var.Lb = false;
                    fe2Var.b2 = i3;
                    break;
                } else {
                    yd2Var.B0(i3, b3, this.b);
                    break;
                }
            case 19:
                boolean z6 = this.b;
                ag2 ag2Var = (ag2) obj;
                if (animator == ag2Var.e) {
                    f = z6 ? 1.0f : 0.0f;
                    ag2Var.d = f;
                    ag2Var.setShown(f);
                    if (!z6) {
                        ag2Var.setVisibility(8);
                    }
                    ag2Var.a(true);
                    break;
                }
                break;
            case 20:
                vg2 vg2Var = (vg2) obj;
                vg2Var.V1 = this.b ? 1.0f : 0.0f;
                vg2Var.y1.setTranslationY((-bm.M(7.0f)) * vg2Var.V1);
                break;
            case 21:
                qn2 qn2Var = (qn2) obj;
                ex exVar = qn2Var.a;
                boolean z7 = this.b;
                qn2Var.d = z7 ? 1.0f : 0.0f;
                exVar.invalidate();
                exVar.setVisibility(z7 ? 0 : 8);
                break;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    break;
                }
                break;
            case 23:
                iq2 iq2Var = (iq2) obj;
                if (iq2Var.y != null && (radialProgressView2 = iq2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        iq2Var.w.setVisibility(4);
                    }
                    iq2Var.y = null;
                    break;
                }
                break;
            case 24:
                tw2 tw2Var = (tw2) obj;
                if (tw2Var.x != null && (radialProgressView3 = tw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        tw2Var.w.setVisibility(4);
                    }
                    tw2Var.x = null;
                    break;
                }
                break;
            case 25:
                mz2 mz2Var = (mz2) obj;
                AnimatorSet animatorSet4 = mz2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    mz2Var.T = null;
                    if (!this.b) {
                        mz2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 26:
                if (this.b) {
                    ((w63) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 27:
                z73 z73Var = (z73) obj;
                jd9 jd9Var = z73Var.n;
                z73Var.k();
                z73Var.l();
                boolean z8 = this.b;
                z73Var.a(z8);
                z73Var.m.invalidateOutline();
                z73Var.j = z8 ? 1.0f : 0.0f;
                if (z8) {
                    z73Var.k = true;
                    z73Var.a.invalidate();
                }
                jd9Var.setCustomEmojiEnterProgress(Utilities.i(z73Var.j, 1.0f, 0.0f));
                if (!z8) {
                    jd9Var.setImportantForAccessibility(0);
                    jd9Var.setSkipDraw(false);
                    z73Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = z73Var.z;
                    jd9Var.setCustomEmojiReactionsBackground((b4 == 4 || b4 == 5) ? false : true);
                }
                z73Var.D = false;
                break;
            case 28:
                lj3 lj3Var = (lj3) obj;
                lj3Var.e0 = this.b ? 1.0f : 0.0f;
                lj3Var.b();
                break;
            default:
                u14 u14Var = (u14) obj;
                x14 x14Var = u14Var.O;
                if (x14Var.U && !u14Var.h) {
                    if (!this.b && !u14Var.n) {
                        u14Var.setBackground(null);
                        break;
                    } else if (u14Var.getBackground() == null) {
                        u14Var.setBackground(cyb.V(x14Var.k(), 8, 8));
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
                    ((lj3) this.c).performHapticFeedback(3);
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

    public a8(zb2 zb2Var) {
        this.a = (byte) 17;
        this.c = zb2Var;
    }
}
