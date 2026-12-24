// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import android.view.WindowManager;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.p;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                bm0 bm0Var = (bm0) obj;
                AnimatorSet animatorSet2 = bm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    bm0Var.h = null;
                    break;
                }
                break;
            case 12:
                ((pj1) obj).n = null;
                break;
            case 13:
                zv1 zv1Var = (zv1) obj;
                AnimatorSet animatorSet3 = zv1Var.X0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    zv1Var.X0 = null;
                    break;
                }
                break;
            case 14:
                ((u22) obj).p2 = null;
                break;
            case 15:
                ((eb2) obj).h = null;
                break;
            case 16:
                this.b = true;
                break;
            case 22:
                ((gq2) obj).y = null;
                break;
            case 23:
                ((qw2) obj).x = null;
                break;
            case 24:
                jz2 jz2Var = (jz2) obj;
                AnimatorSet animatorSet4 = jz2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    jz2Var.T = null;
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
                c8Var.setTextColor(fp2.f(f, -1, -9194260));
                c8Var.setIconColor(fp2.f(f, -1, -9194260));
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
                    sl4 sl4Var = ((cd0) md0Var).H;
                    if (sl4Var.a) {
                        sl4Var.a = false;
                        if (((cd0) sl4Var.d).getParent() != null) {
                            ((WindowManager) sl4Var.c).removeView((cd0) sl4Var.d);
                        }
                        cd0 cd0Var = (cd0) sl4Var.d;
                        cd0Var.F = true;
                        jd0 jd0Var = cd0Var.E;
                        if (jd0Var != null) {
                            if (jd0Var.g) {
                                jd0Var.g = false;
                                jd0Var.b.n(jd0Var.a, jd0Var.e);
                            }
                            cd0Var.E = null;
                        }
                        sl4Var.d = null;
                        ((ViewGroup) sl4Var.b).requestDisallowInterceptTouchEvent(false);
                        sl4Var.b = null;
                        sl4Var.c = null;
                        break;
                    }
                }
                break;
            case 5:
                bm0 bm0Var = (bm0) obj;
                AnimatorSet animatorSet2 = bm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        bm0Var.c.setVisibility(4);
                        break;
                    } else {
                        bm0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                ps0 ps0Var = (ps0) obj;
                boolean z3 = this.b;
                ps0Var.x = z3 ? 1.0f : 0.0f;
                ps0Var.r.setTranslationY(bm.M(z3 ? 0.0f : -42.0f));
                ps0Var.n.setTranslationY(bm.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                by0 by0Var = (by0) obj;
                by0Var.S0 = this.b ? 1.0f : 0.0f;
                by0Var.i();
                break;
            case 8:
                b61 b61Var = (b61) obj;
                if (animator == b61Var.g) {
                    b61Var.g = null;
                    b61Var.j = this.b ? 1.0f : 0.0f;
                    b61Var.b();
                    break;
                }
                break;
            case 9:
                l61 l61Var = (l61) obj;
                l61Var.Q = this.b ? 1.0f : 0.0f;
                l61Var.invalidate();
                break;
            case 10:
                ad1 ad1Var = (ad1) obj;
                boolean z4 = this.b;
                if (!z4) {
                    ad1Var.r.setVisibility(8);
                    wc1 wc1Var = ad1Var.N;
                    if (wc1Var != null) {
                        wc1Var.setVisibility(8);
                    }
                }
                if (z4) {
                    ad1Var.f.getEditText().setAllowDrawCursor(true);
                }
                ad1Var.c(z4);
                break;
            case 11:
                ((bg1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 12:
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
            case 13:
                zv1 zv1Var = (zv1) obj;
                AnimatorSet animatorSet3 = zv1Var.X0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        zv1Var.K0.setVisibility(4);
                        break;
                    } else {
                        (zv1Var.G0 ? zv1Var.H0 : zv1Var.F0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 14:
                u22 u22Var = (u22) obj;
                if (u22Var.p2 != null && this.b && u22Var.b2) {
                    i22 i22Var = u22Var.H1;
                    if (i22Var == null || i22Var.X()) {
                        u22Var.B2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                eb2 eb2Var = (eb2) obj;
                if (eb2Var.h != null && (radialProgressView = eb2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        eb2Var.f.setVisibility(4);
                    }
                    eb2Var.h = null;
                    break;
                }
                break;
            case 16:
                yb2 yb2Var = (yb2) obj;
                if (!this.b) {
                    mf0 mf0Var = yb2Var.h;
                    yb2Var.h = yb2Var.n;
                    yb2Var.n = mf0Var;
                    mf0Var.setVisibility(8);
                    yb2Var.n.setAlpha(0.0f);
                    yb2Var.h.setVisibility(0);
                    yb2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 17:
                yd2 yd2Var = (yd2) obj;
                fe2 fe2Var = yd2Var.Ab;
                int b2 = fe2Var.b();
                int i = yd2Var.Ib;
                if (i == b2) {
                    yd2Var.Lb = false;
                    fe2Var.b2 = i;
                    break;
                } else {
                    yd2Var.C0(i, b2, this.b);
                    break;
                }
            case 18:
                boolean z5 = this.b;
                ag2 ag2Var = (ag2) obj;
                if (animator == ag2Var.e) {
                    f = z5 ? 1.0f : 0.0f;
                    ag2Var.d = f;
                    ag2Var.setShown(f);
                    if (!z5) {
                        ag2Var.setVisibility(8);
                    }
                    ag2Var.a(true);
                    break;
                }
                break;
            case 19:
                vg2 vg2Var = (vg2) obj;
                vg2Var.V1 = this.b ? 1.0f : 0.0f;
                vg2Var.y1.setTranslationY((-bm.M(7.0f)) * vg2Var.V1);
                break;
            case 20:
                on2 on2Var = (on2) obj;
                ex exVar = on2Var.a;
                boolean z6 = this.b;
                on2Var.d = z6 ? 1.0f : 0.0f;
                exVar.invalidate();
                exVar.setVisibility(z6 ? 0 : 8);
                break;
            case 21:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    break;
                }
                break;
            case 22:
                gq2 gq2Var = (gq2) obj;
                if (gq2Var.y != null && (radialProgressView2 = gq2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        gq2Var.w.setVisibility(4);
                    }
                    gq2Var.y = null;
                    break;
                }
                break;
            case 23:
                qw2 qw2Var = (qw2) obj;
                if (qw2Var.x != null && (radialProgressView3 = qw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        qw2Var.w.setVisibility(4);
                    }
                    qw2Var.x = null;
                    break;
                }
                break;
            case 24:
                jz2 jz2Var = (jz2) obj;
                AnimatorSet animatorSet4 = jz2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    jz2Var.T = null;
                    if (!this.b) {
                        jz2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 25:
                if (this.b) {
                    ((r63) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 26:
                u73 u73Var = (u73) obj;
                hf9 hf9Var = u73Var.n;
                u73Var.k();
                u73Var.l();
                boolean z7 = this.b;
                u73Var.a(z7);
                u73Var.m.invalidateOutline();
                u73Var.j = z7 ? 1.0f : 0.0f;
                if (z7) {
                    u73Var.k = true;
                    u73Var.a.invalidate();
                }
                hf9Var.setCustomEmojiEnterProgress(Utilities.i(u73Var.j, 1.0f, 0.0f));
                if (!z7) {
                    hf9Var.setImportantForAccessibility(0);
                    hf9Var.setSkipDraw(false);
                    u73Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = u73Var.z;
                    hf9Var.setCustomEmojiReactionsBackground((b3 == 4 || b3 == 5) ? false : true);
                }
                u73Var.D = false;
                break;
            case 27:
                kj3 kj3Var = (kj3) obj;
                kj3Var.e0 = this.b ? 1.0f : 0.0f;
                kj3Var.b();
                break;
            case 28:
                u14 u14Var = (u14) obj;
                x14 x14Var = u14Var.O;
                if (x14Var.U && !u14Var.h) {
                    if (!this.b && !u14Var.n) {
                        u14Var.setBackground(null);
                        break;
                    } else if (u14Var.getBackground() == null) {
                        u14Var.setBackground(p0c.W(x14Var.k(), 8, 8));
                        break;
                    }
                }
                break;
            default:
                ej4 ej4Var = (ej4) obj;
                ej4Var.s = this.b ? 1.0f : 0.0f;
                ej4Var.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((kj3) this.c).performHapticFeedback(3);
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

    public a8(yb2 yb2Var) {
        this.a = (byte) 16;
        this.c = yb2Var;
    }
}
