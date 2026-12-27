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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                ((fl1) obj).n = null;
                break;
            case 13:
                rx1 rx1Var = (rx1) obj;
                AnimatorSet animatorSet3 = rx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    rx1Var.a1 = null;
                    break;
                }
                break;
            case 14:
                ((t42) obj).s2 = null;
                break;
            case 15:
                ((cd2) obj).h = null;
                break;
            case 16:
                this.b = true;
                break;
            case 22:
                ((is2) obj).y = null;
                break;
            case 23:
                ((ty2) obj).x = null;
                break;
            case 24:
                l13 l13Var = (l13) obj;
                AnimatorSet animatorSet4 = l13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    l13Var.W = null;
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
        bl1 bl1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                c8 c8Var = (c8) obj;
                f = this.b ? 1.0f : 0.0f;
                c8Var.setTextColor(gr2.f(f, -1, -9194260));
                c8Var.setIconColor(gr2.f(f, -1, -9194260));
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
                    mq4 mq4Var = ((le0) ve0Var).K;
                    if (mq4Var.a) {
                        mq4Var.a = false;
                        if (((le0) mq4Var.d).getParent() != null) {
                            ((WindowManager) mq4Var.c).removeView((le0) mq4Var.d);
                        }
                        le0 le0Var = (le0) mq4Var.d;
                        le0Var.I = true;
                        se0 se0Var = le0Var.H;
                        if (se0Var != null) {
                            if (se0Var.g) {
                                se0Var.g = false;
                                se0Var.b.n(se0Var.a, se0Var.e);
                            }
                            le0Var.H = null;
                        }
                        mq4Var.d = null;
                        ((ViewGroup) mq4Var.b).requestDisallowInterceptTouchEvent(false);
                        mq4Var.b = null;
                        mq4Var.c = null;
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
                p71 p71Var = (p71) obj;
                if (animator == p71Var.g) {
                    p71Var.g = null;
                    p71Var.j = this.b ? 1.0f : 0.0f;
                    p71Var.b();
                    break;
                }
                break;
            case 9:
                z71 z71Var = (z71) obj;
                z71Var.T = this.b ? 1.0f : 0.0f;
                z71Var.invalidate();
                break;
            case 10:
                ne1 ne1Var = (ne1) obj;
                boolean z4 = this.b;
                if (!z4) {
                    ne1Var.r.setVisibility(8);
                    je1 je1Var = ne1Var.Q;
                    if (je1Var != null) {
                        je1Var.setVisibility(8);
                    }
                }
                if (z4) {
                    ne1Var.f.getEditText().setAllowDrawCursor(true);
                }
                ne1Var.c(z4);
                break;
            case 11:
                ((qh1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 12:
                fl1 fl1Var = (fl1) obj;
                if (fl1Var.n != null && (bl1Var = fl1Var.h) != null) {
                    if (this.b) {
                        bl1Var.setVisibility(4);
                    } else {
                        fl1Var.r.setVisibility(4);
                    }
                    fl1Var.n = null;
                    break;
                }
                break;
            case 13:
                rx1 rx1Var = (rx1) obj;
                AnimatorSet animatorSet3 = rx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        rx1Var.N0.setVisibility(4);
                        break;
                    } else {
                        (rx1Var.J0 ? rx1Var.K0 : rx1Var.I0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 14:
                t42 t42Var = (t42) obj;
                if (t42Var.s2 != null && this.b && t42Var.e2) {
                    h42 h42Var = t42Var.K1;
                    if (h42Var == null || h42Var.X()) {
                        t42Var.E2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                cd2 cd2Var = (cd2) obj;
                if (cd2Var.h != null && (radialProgressView = cd2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        cd2Var.f.setVisibility(4);
                    }
                    cd2Var.h = null;
                    break;
                }
                break;
            case 16:
                vd2 vd2Var = (vd2) obj;
                if (!this.b) {
                    vg0 vg0Var = vd2Var.h;
                    vd2Var.h = vd2Var.n;
                    vd2Var.n = vg0Var;
                    vg0Var.setVisibility(8);
                    vd2Var.n.setAlpha(0.0f);
                    vd2Var.h.setVisibility(0);
                    vd2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 17:
                wf2 wf2Var = (wf2) obj;
                dg2 dg2Var = wf2Var.Hb;
                int b2 = dg2Var.b();
                int i = wf2Var.Pb;
                if (i == b2) {
                    wf2Var.Sb = false;
                    dg2Var.d2 = i;
                    break;
                } else {
                    wf2Var.C0(i, b2, this.b);
                    break;
                }
            case 18:
                boolean z5 = this.b;
                xh2 xh2Var = (xh2) obj;
                if (animator == xh2Var.e) {
                    f = z5 ? 1.0f : 0.0f;
                    xh2Var.d = f;
                    xh2Var.setShown(f);
                    if (!z5) {
                        xh2Var.setVisibility(8);
                    }
                    xh2Var.a(true);
                    break;
                }
                break;
            case 19:
                ti2 ti2Var = (ti2) obj;
                ti2Var.Y1 = this.b ? 1.0f : 0.0f;
                ti2Var.B1.setTranslationY((-an.M(7.0f)) * ti2Var.Y1);
                break;
            case 20:
                np2 np2Var = (np2) obj;
                fy fyVar = np2Var.a;
                boolean z6 = this.b;
                np2Var.d = z6 ? 1.0f : 0.0f;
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
                is2 is2Var = (is2) obj;
                if (is2Var.y != null && (radialProgressView2 = is2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        is2Var.w.setVisibility(4);
                    }
                    is2Var.y = null;
                    break;
                }
                break;
            case 23:
                ty2 ty2Var = (ty2) obj;
                if (ty2Var.x != null && (radialProgressView3 = ty2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        ty2Var.w.setVisibility(4);
                    }
                    ty2Var.x = null;
                    break;
                }
                break;
            case 24:
                l13 l13Var = (l13) obj;
                AnimatorSet animatorSet4 = l13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    l13Var.W = null;
                    if (!this.b) {
                        l13Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 25:
                if (this.b) {
                    ((u83) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 26:
                x93 x93Var = (x93) obj;
                vl9 vl9Var = x93Var.n;
                x93Var.k();
                x93Var.l();
                boolean z7 = this.b;
                x93Var.a(z7);
                x93Var.m.invalidateOutline();
                x93Var.j = z7 ? 1.0f : 0.0f;
                if (z7) {
                    x93Var.k = true;
                    x93Var.a.invalidate();
                }
                vl9Var.setCustomEmojiEnterProgress(Utilities.i(x93Var.j, 1.0f, 0.0f));
                if (!z7) {
                    vl9Var.setImportantForAccessibility(0);
                    vl9Var.setSkipDraw(false);
                    x93Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = x93Var.z;
                    vl9Var.setCustomEmojiReactionsBackground((b3 == 4 || b3 == 5) ? false : true);
                }
                x93Var.D = false;
                break;
            case 27:
                xm3 xm3Var = (xm3) obj;
                xm3Var.h0 = this.b ? 1.0f : 0.0f;
                xm3Var.b();
                break;
            case 28:
                r54 r54Var = (r54) obj;
                u54 u54Var = r54Var.R;
                if (u54Var.a0 && !r54Var.h) {
                    if (!this.b && !r54Var.n) {
                        r54Var.setBackground(null);
                        break;
                    } else if (r54Var.getBackground() == null) {
                        r54Var.setBackground(ord.W(u54Var.k(), 8, 8));
                        break;
                    }
                }
                break;
            default:
                tn4 tn4Var = (tn4) obj;
                tn4Var.s = this.b ? 1.0f : 0.0f;
                tn4Var.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((xm3) this.c).performHapticFeedback(3);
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

    public a8(vd2 vd2Var) {
        this.a = (byte) 16;
        this.c = vd2Var;
    }
}
