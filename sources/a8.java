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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                AnimatorSet[] animatorSetArr = ((df) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 5:
                pn0 pn0Var = (pn0) obj;
                AnimatorSet animatorSet2 = pn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    pn0Var.h = null;
                    break;
                }
                break;
            case 12:
                ((el1) obj).n = null;
                break;
            case 13:
                qx1 qx1Var = (qx1) obj;
                AnimatorSet animatorSet3 = qx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qx1Var.a1 = null;
                    break;
                }
                break;
            case 14:
                ((s42) obj).s2 = null;
                break;
            case 15:
                ((bd2) obj).h = null;
                break;
            case 16:
                this.b = true;
                break;
            case 22:
                ((hs2) obj).y = null;
                break;
            case 23:
                ((sy2) obj).x = null;
                break;
            case 24:
                k13 k13Var = (k13) obj;
                AnimatorSet animatorSet4 = k13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    k13Var.W = null;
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
        al1 al1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                c8 c8Var = (c8) obj;
                f = this.b ? 1.0f : 0.0f;
                c8Var.setTextColor(fr2.f(f, -1, -9194260));
                c8Var.setIconColor(fr2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((df) obj).J;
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
                oVar.u0.setTranslationY(((1.0f - f) * an.M(51.0f)) + oVar.t0);
                if (!z2) {
                    oVar.u0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((s40) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                ve0 ve0Var = (ve0) obj;
                if (!this.b) {
                    ve0Var.setVisibility(4);
                    lq4 lq4Var = ((le0) ve0Var).K;
                    if (lq4Var.a) {
                        lq4Var.a = false;
                        if (((le0) lq4Var.d).getParent() != null) {
                            ((WindowManager) lq4Var.c).removeView((le0) lq4Var.d);
                        }
                        le0 le0Var = (le0) lq4Var.d;
                        le0Var.I = true;
                        se0 se0Var = le0Var.H;
                        if (se0Var != null) {
                            if (se0Var.g) {
                                se0Var.g = false;
                                se0Var.b.n(se0Var.a, se0Var.e);
                            }
                            le0Var.H = null;
                        }
                        lq4Var.d = null;
                        ((ViewGroup) lq4Var.b).requestDisallowInterceptTouchEvent(false);
                        lq4Var.b = null;
                        lq4Var.c = null;
                        break;
                    }
                }
                break;
            case 5:
                pn0 pn0Var = (pn0) obj;
                AnimatorSet animatorSet2 = pn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        pn0Var.c.setVisibility(4);
                        break;
                    } else {
                        pn0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                cu0 cu0Var = (cu0) obj;
                boolean z3 = this.b;
                cu0Var.x = z3 ? 1.0f : 0.0f;
                cu0Var.r.setTranslationY(an.M(z3 ? 0.0f : -42.0f));
                cu0Var.n.setTranslationY(an.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                nz0 nz0Var = (nz0) obj;
                nz0Var.V0 = this.b ? 1.0f : 0.0f;
                nz0Var.h();
                break;
            case 8:
                o71 o71Var = (o71) obj;
                if (animator == o71Var.g) {
                    o71Var.g = null;
                    o71Var.j = this.b ? 1.0f : 0.0f;
                    o71Var.b();
                    break;
                }
                break;
            case 9:
                y71 y71Var = (y71) obj;
                y71Var.T = this.b ? 1.0f : 0.0f;
                y71Var.invalidate();
                break;
            case 10:
                me1 me1Var = (me1) obj;
                boolean z4 = this.b;
                if (!z4) {
                    me1Var.r.setVisibility(8);
                    ie1 ie1Var = me1Var.Q;
                    if (ie1Var != null) {
                        ie1Var.setVisibility(8);
                    }
                }
                if (z4) {
                    me1Var.f.getEditText().setAllowDrawCursor(true);
                }
                me1Var.c(z4);
                break;
            case 11:
                ((ph1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 12:
                el1 el1Var = (el1) obj;
                if (el1Var.n != null && (al1Var = el1Var.h) != null) {
                    if (this.b) {
                        al1Var.setVisibility(4);
                    } else {
                        el1Var.r.setVisibility(4);
                    }
                    el1Var.n = null;
                    break;
                }
                break;
            case 13:
                qx1 qx1Var = (qx1) obj;
                AnimatorSet animatorSet3 = qx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        qx1Var.N0.setVisibility(4);
                        break;
                    } else {
                        (qx1Var.J0 ? qx1Var.K0 : qx1Var.I0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 14:
                s42 s42Var = (s42) obj;
                if (s42Var.s2 != null && this.b && s42Var.e2) {
                    g42 g42Var = s42Var.K1;
                    if (g42Var == null || g42Var.X()) {
                        s42Var.E2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                bd2 bd2Var = (bd2) obj;
                if (bd2Var.h != null && (radialProgressView = bd2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        bd2Var.f.setVisibility(4);
                    }
                    bd2Var.h = null;
                    break;
                }
                break;
            case 16:
                ud2 ud2Var = (ud2) obj;
                if (!this.b) {
                    vg0 vg0Var = ud2Var.h;
                    ud2Var.h = ud2Var.n;
                    ud2Var.n = vg0Var;
                    vg0Var.setVisibility(8);
                    ud2Var.n.setAlpha(0.0f);
                    ud2Var.h.setVisibility(0);
                    ud2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 17:
                vf2 vf2Var = (vf2) obj;
                cg2 cg2Var = vf2Var.Hb;
                int b2 = cg2Var.b();
                int i = vf2Var.Pb;
                if (i == b2) {
                    vf2Var.Sb = false;
                    cg2Var.d2 = i;
                    break;
                } else {
                    vf2Var.C0(i, b2, this.b);
                    break;
                }
            case 18:
                boolean z5 = this.b;
                wh2 wh2Var = (wh2) obj;
                if (animator == wh2Var.e) {
                    f = z5 ? 1.0f : 0.0f;
                    wh2Var.d = f;
                    wh2Var.setShown(f);
                    if (!z5) {
                        wh2Var.setVisibility(8);
                    }
                    wh2Var.a(true);
                    break;
                }
                break;
            case 19:
                si2 si2Var = (si2) obj;
                si2Var.Y1 = this.b ? 1.0f : 0.0f;
                si2Var.B1.setTranslationY((-an.M(7.0f)) * si2Var.Y1);
                break;
            case 20:
                mp2 mp2Var = (mp2) obj;
                fy fyVar = mp2Var.a;
                boolean z6 = this.b;
                mp2Var.d = z6 ? 1.0f : 0.0f;
                fyVar.invalidate();
                fyVar.setVisibility(z6 ? 0 : 8);
                break;
            case 21:
                if (!this.b) {
                    ((q) obj).L.setVisibility(8);
                    break;
                }
                break;
            case 22:
                hs2 hs2Var = (hs2) obj;
                if (hs2Var.y != null && (radialProgressView2 = hs2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        hs2Var.w.setVisibility(4);
                    }
                    hs2Var.y = null;
                    break;
                }
                break;
            case 23:
                sy2 sy2Var = (sy2) obj;
                if (sy2Var.x != null && (radialProgressView3 = sy2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        sy2Var.w.setVisibility(4);
                    }
                    sy2Var.x = null;
                    break;
                }
                break;
            case 24:
                k13 k13Var = (k13) obj;
                AnimatorSet animatorSet4 = k13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    k13Var.W = null;
                    if (!this.b) {
                        k13Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 25:
                if (this.b) {
                    ((t83) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 26:
                w93 w93Var = (w93) obj;
                wk9 wk9Var = w93Var.n;
                w93Var.k();
                w93Var.l();
                boolean z7 = this.b;
                w93Var.a(z7);
                w93Var.m.invalidateOutline();
                w93Var.j = z7 ? 1.0f : 0.0f;
                if (z7) {
                    w93Var.k = true;
                    w93Var.a.invalidate();
                }
                wk9Var.setCustomEmojiEnterProgress(Utilities.i(w93Var.j, 1.0f, 0.0f));
                if (!z7) {
                    wk9Var.setImportantForAccessibility(0);
                    wk9Var.setSkipDraw(false);
                    w93Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = w93Var.z;
                    wk9Var.setCustomEmojiReactionsBackground((b3 == 4 || b3 == 5) ? false : true);
                }
                w93Var.D = false;
                break;
            case 27:
                wm3 wm3Var = (wm3) obj;
                wm3Var.h0 = this.b ? 1.0f : 0.0f;
                wm3Var.b();
                break;
            case 28:
                q54 q54Var = (q54) obj;
                t54 t54Var = q54Var.R;
                if (t54Var.a0 && !q54Var.h) {
                    if (!this.b && !q54Var.n) {
                        q54Var.setBackground(null);
                        break;
                    } else if (q54Var.getBackground() == null) {
                        q54Var.setBackground(fqd.W(t54Var.k(), 8, 8));
                        break;
                    }
                }
                break;
            default:
                sn4 sn4Var = (sn4) obj;
                sn4Var.s = this.b ? 1.0f : 0.0f;
                sn4Var.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((wm3) this.c).performHapticFeedback(3);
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

    public a8(ud2 ud2Var) {
        this.a = (byte) 16;
        this.c = ud2Var;
    }
}
