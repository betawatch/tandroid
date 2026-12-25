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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                sn0 sn0Var = (sn0) obj;
                AnimatorSet animatorSet2 = sn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    sn0Var.h = null;
                    break;
                }
                break;
            case 12:
                ((jl1) obj).n = null;
                break;
            case 13:
                wx1 wx1Var = (wx1) obj;
                AnimatorSet animatorSet3 = wx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    wx1Var.a1 = null;
                    break;
                }
                break;
            case 14:
                ((y42) obj).s2 = null;
                break;
            case 15:
                ((id2) obj).h = null;
                break;
            case 16:
                this.b = true;
                break;
            case 22:
                ((os2) obj).y = null;
                break;
            case 23:
                ((zy2) obj).x = null;
                break;
            case 24:
                r13 r13Var = (r13) obj;
                AnimatorSet animatorSet4 = r13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    r13Var.W = null;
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
        fl1 fl1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                c8 c8Var = (c8) obj;
                f = this.b ? 1.0f : 0.0f;
                c8Var.setTextColor(mr2.f(f, -1, -9194260));
                c8Var.setIconColor(mr2.f(f, -1, -9194260));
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
                    tq4 tq4Var = ((ne0) xe0Var).K;
                    if (tq4Var.a) {
                        tq4Var.a = false;
                        if (((ne0) tq4Var.d).getParent() != null) {
                            ((WindowManager) tq4Var.c).removeView((ne0) tq4Var.d);
                        }
                        ne0 ne0Var = (ne0) tq4Var.d;
                        ne0Var.I = true;
                        ue0 ue0Var = ne0Var.H;
                        if (ue0Var != null) {
                            if (ue0Var.g) {
                                ue0Var.g = false;
                                ue0Var.b.n(ue0Var.a, ue0Var.e);
                            }
                            ne0Var.H = null;
                        }
                        tq4Var.d = null;
                        ((ViewGroup) tq4Var.b).requestDisallowInterceptTouchEvent(false);
                        tq4Var.b = null;
                        tq4Var.c = null;
                        break;
                    }
                }
                break;
            case 5:
                sn0 sn0Var = (sn0) obj;
                AnimatorSet animatorSet2 = sn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        sn0Var.c.setVisibility(4);
                        break;
                    } else {
                        sn0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                gu0 gu0Var = (gu0) obj;
                boolean z3 = this.b;
                gu0Var.x = z3 ? 1.0f : 0.0f;
                gu0Var.r.setTranslationY(cn.M(z3 ? 0.0f : -42.0f));
                gu0Var.n.setTranslationY(cn.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                rz0 rz0Var = (rz0) obj;
                rz0Var.V0 = this.b ? 1.0f : 0.0f;
                rz0Var.h();
                break;
            case 8:
                t71 t71Var = (t71) obj;
                if (animator == t71Var.g) {
                    t71Var.g = null;
                    t71Var.j = this.b ? 1.0f : 0.0f;
                    t71Var.b();
                    break;
                }
                break;
            case 9:
                d81 d81Var = (d81) obj;
                d81Var.T = this.b ? 1.0f : 0.0f;
                d81Var.invalidate();
                break;
            case 10:
                re1 re1Var = (re1) obj;
                boolean z4 = this.b;
                if (!z4) {
                    re1Var.r.setVisibility(8);
                    ne1 ne1Var = re1Var.Q;
                    if (ne1Var != null) {
                        ne1Var.setVisibility(8);
                    }
                }
                if (z4) {
                    re1Var.f.getEditText().setAllowDrawCursor(true);
                }
                re1Var.c(z4);
                break;
            case 11:
                ((uh1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 12:
                jl1 jl1Var = (jl1) obj;
                if (jl1Var.n != null && (fl1Var = jl1Var.h) != null) {
                    if (this.b) {
                        fl1Var.setVisibility(4);
                    } else {
                        jl1Var.r.setVisibility(4);
                    }
                    jl1Var.n = null;
                    break;
                }
                break;
            case 13:
                wx1 wx1Var = (wx1) obj;
                AnimatorSet animatorSet3 = wx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        wx1Var.N0.setVisibility(4);
                        break;
                    } else {
                        (wx1Var.J0 ? wx1Var.K0 : wx1Var.I0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 14:
                y42 y42Var = (y42) obj;
                if (y42Var.s2 != null && this.b && y42Var.e2) {
                    m42 m42Var = y42Var.K1;
                    if (m42Var == null || m42Var.X()) {
                        y42Var.E2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                id2 id2Var = (id2) obj;
                if (id2Var.h != null && (radialProgressView = id2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        id2Var.f.setVisibility(4);
                    }
                    id2Var.h = null;
                    break;
                }
                break;
            case 16:
                ce2 ce2Var = (ce2) obj;
                if (!this.b) {
                    yg0 yg0Var = ce2Var.h;
                    ce2Var.h = ce2Var.n;
                    ce2Var.n = yg0Var;
                    yg0Var.setVisibility(8);
                    ce2Var.n.setAlpha(0.0f);
                    ce2Var.h.setVisibility(0);
                    ce2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 17:
                dg2 dg2Var = (dg2) obj;
                kg2 kg2Var = dg2Var.Hb;
                int b2 = kg2Var.b();
                int i = dg2Var.Pb;
                if (i == b2) {
                    dg2Var.Sb = false;
                    kg2Var.d2 = i;
                    break;
                } else {
                    dg2Var.C0(i, b2, this.b);
                    break;
                }
            case 18:
                boolean z5 = this.b;
                ei2 ei2Var = (ei2) obj;
                if (animator == ei2Var.e) {
                    f = z5 ? 1.0f : 0.0f;
                    ei2Var.d = f;
                    ei2Var.setShown(f);
                    if (!z5) {
                        ei2Var.setVisibility(8);
                    }
                    ei2Var.a(true);
                    break;
                }
                break;
            case 19:
                aj2 aj2Var = (aj2) obj;
                aj2Var.Y1 = this.b ? 1.0f : 0.0f;
                aj2Var.B1.setTranslationY((-cn.M(7.0f)) * aj2Var.Y1);
                break;
            case 20:
                tp2 tp2Var = (tp2) obj;
                hy hyVar = tp2Var.a;
                boolean z6 = this.b;
                tp2Var.d = z6 ? 1.0f : 0.0f;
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
                os2 os2Var = (os2) obj;
                if (os2Var.y != null && (radialProgressView2 = os2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        os2Var.w.setVisibility(4);
                    }
                    os2Var.y = null;
                    break;
                }
                break;
            case 23:
                zy2 zy2Var = (zy2) obj;
                if (zy2Var.x != null && (radialProgressView3 = zy2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        zy2Var.w.setVisibility(4);
                    }
                    zy2Var.x = null;
                    break;
                }
                break;
            case 24:
                r13 r13Var = (r13) obj;
                AnimatorSet animatorSet4 = r13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    r13Var.W = null;
                    if (!this.b) {
                        r13Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 25:
                if (this.b) {
                    ((b93) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 26:
                ea3 ea3Var = (ea3) obj;
                bl9 bl9Var = ea3Var.n;
                ea3Var.k();
                ea3Var.l();
                boolean z7 = this.b;
                ea3Var.a(z7);
                ea3Var.m.invalidateOutline();
                ea3Var.j = z7 ? 1.0f : 0.0f;
                if (z7) {
                    ea3Var.k = true;
                    ea3Var.a.invalidate();
                }
                bl9Var.setCustomEmojiEnterProgress(Utilities.i(ea3Var.j, 1.0f, 0.0f));
                if (!z7) {
                    bl9Var.setImportantForAccessibility(0);
                    bl9Var.setSkipDraw(false);
                    ea3Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = ea3Var.z;
                    bl9Var.setCustomEmojiReactionsBackground((b3 == 4 || b3 == 5) ? false : true);
                }
                ea3Var.D = false;
                break;
            case 27:
                cn3 cn3Var = (cn3) obj;
                cn3Var.h0 = this.b ? 1.0f : 0.0f;
                cn3Var.b();
                break;
            case 28:
                v54 v54Var = (v54) obj;
                y54 y54Var = v54Var.R;
                if (y54Var.a0 && !v54Var.h) {
                    if (!this.b && !v54Var.n) {
                        v54Var.setBackground(null);
                        break;
                    } else if (v54Var.getBackground() == null) {
                        v54Var.setBackground(d7c.W(y54Var.k(), 8, 8));
                        break;
                    }
                }
                break;
            default:
                yn4 yn4Var = (yn4) obj;
                yn4Var.s = this.b ? 1.0f : 0.0f;
                yn4Var.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((cn3) this.c).performHapticFeedback(3);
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

    public a8(ce2 ce2Var) {
        this.a = (byte) 16;
        this.c = ce2Var;
    }
}
