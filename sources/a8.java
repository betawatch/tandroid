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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                km0 km0Var = (km0) obj;
                AnimatorSet animatorSet2 = km0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    km0Var.h = null;
                    break;
                }
                break;
            case 12:
                ((xi1) obj).n = null;
                break;
            case 13:
                ku1 ku1Var = (ku1) obj;
                AnimatorSet animatorSet3 = ku1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ku1Var.a1 = null;
                    break;
                }
                break;
            case 14:
                ((f12) obj).s2 = null;
                break;
            case 15:
                ((b92) obj).h = null;
                break;
            case 16:
                this.b = true;
                break;
            case 22:
                ((kn2) obj).y = null;
                break;
            case 23:
                ((pt2) obj).x = null;
                break;
            case 24:
                ew2 ew2Var = (ew2) obj;
                AnimatorSet animatorSet4 = ew2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ew2Var.W = null;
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
        ti1 ti1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                c8 c8Var = (c8) obj;
                f = this.b ? 1.0f : 0.0f;
                c8Var.setTextColor(im2.f(f, -1, -9194260));
                c8Var.setIconColor(im2.f(f, -1, -9194260));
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
                ((x30) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                xd0 xd0Var = (xd0) obj;
                if (!this.b) {
                    xd0Var.setVisibility(4);
                    mi4 mi4Var = ((od0) xd0Var).K;
                    if (mi4Var.b) {
                        mi4Var.b = false;
                        if (((od0) mi4Var.e).getParent() != null) {
                            ((WindowManager) mi4Var.d).removeView((od0) mi4Var.e);
                        }
                        od0 od0Var = (od0) mi4Var.e;
                        od0Var.I = true;
                        sd0 sd0Var = od0Var.H;
                        if (sd0Var != null) {
                            if (sd0Var.g) {
                                sd0Var.g = false;
                                sd0Var.b.n(sd0Var.a, sd0Var.e);
                            }
                            od0Var.H = null;
                        }
                        mi4Var.e = null;
                        ((ViewGroup) mi4Var.c).requestDisallowInterceptTouchEvent(false);
                        mi4Var.c = null;
                        mi4Var.d = null;
                        break;
                    }
                }
                break;
            case 5:
                km0 km0Var = (km0) obj;
                AnimatorSet animatorSet2 = km0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        km0Var.c.setVisibility(4);
                        break;
                    } else {
                        km0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                rs0 rs0Var = (rs0) obj;
                boolean z3 = this.b;
                rs0Var.x = z3 ? 1.0f : 0.0f;
                rs0Var.r.setTranslationY(pm.M(z3 ? 0.0f : -42.0f));
                rs0Var.n.setTranslationY(pm.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                xx0 xx0Var = (xx0) obj;
                xx0Var.V0 = this.b ? 1.0f : 0.0f;
                xx0Var.i();
                break;
            case 8:
                u51 u51Var = (u51) obj;
                if (animator == u51Var.g) {
                    u51Var.g = null;
                    u51Var.j = this.b ? 1.0f : 0.0f;
                    u51Var.b();
                    break;
                }
                break;
            case 9:
                e61 e61Var = (e61) obj;
                e61Var.T = this.b ? 1.0f : 0.0f;
                e61Var.invalidate();
                break;
            case 10:
                kc1 kc1Var = (kc1) obj;
                boolean z4 = this.b;
                if (!z4) {
                    kc1Var.r.setVisibility(8);
                    gc1 gc1Var = kc1Var.Q;
                    if (gc1Var != null) {
                        gc1Var.setVisibility(8);
                    }
                }
                if (z4) {
                    kc1Var.f.getEditText().setAllowDrawCursor(true);
                }
                kc1Var.c(z4);
                break;
            case 11:
                ((of1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 12:
                xi1 xi1Var = (xi1) obj;
                if (xi1Var.n != null && (ti1Var = xi1Var.h) != null) {
                    if (this.b) {
                        ti1Var.setVisibility(4);
                    } else {
                        xi1Var.r.setVisibility(4);
                    }
                    xi1Var.n = null;
                    break;
                }
                break;
            case 13:
                ku1 ku1Var = (ku1) obj;
                AnimatorSet animatorSet3 = ku1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        ku1Var.N0.setVisibility(4);
                        break;
                    } else {
                        (ku1Var.J0 ? ku1Var.K0 : ku1Var.I0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 14:
                f12 f12Var = (f12) obj;
                if (f12Var.s2 != null && this.b && f12Var.e2) {
                    t02 t02Var = f12Var.K1;
                    if (t02Var == null || t02Var.X()) {
                        f12Var.E2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                b92 b92Var = (b92) obj;
                if (b92Var.h != null && (radialProgressView = b92Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        b92Var.f.setVisibility(4);
                    }
                    b92Var.h = null;
                    break;
                }
                break;
            case 16:
                q92 q92Var = (q92) obj;
                if (!this.b) {
                    vf0 vf0Var = q92Var.h;
                    q92Var.h = q92Var.n;
                    q92Var.n = vf0Var;
                    vf0Var.setVisibility(8);
                    q92Var.n.setAlpha(0.0f);
                    q92Var.h.setVisibility(0);
                    q92Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 17:
                nb2 nb2Var = (nb2) obj;
                tb2 tb2Var = nb2Var.Vb;
                int b2 = tb2Var.b();
                int i = nb2Var.dc;
                if (i == b2) {
                    nb2Var.gc = false;
                    tb2Var.d2 = i;
                    break;
                } else {
                    nb2Var.C0(i, b2, this.b);
                    break;
                }
            case 18:
                boolean z5 = this.b;
                kd2 kd2Var = (kd2) obj;
                if (animator == kd2Var.e) {
                    f = z5 ? 1.0f : 0.0f;
                    kd2Var.d = f;
                    kd2Var.setShown(f);
                    if (!z5) {
                        kd2Var.setVisibility(8);
                    }
                    kd2Var.a(true);
                    break;
                }
                break;
            case 19:
                be2 be2Var = (be2) obj;
                be2Var.Y1 = this.b ? 1.0f : 0.0f;
                be2Var.B1.setTranslationY((-pm.M(7.0f)) * be2Var.Y1);
                break;
            case 20:
                qk2 qk2Var = (qk2) obj;
                mx mxVar = qk2Var.a;
                boolean z6 = this.b;
                qk2Var.d = z6 ? 1.0f : 0.0f;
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
                kn2 kn2Var = (kn2) obj;
                if (kn2Var.y != null && (radialProgressView2 = kn2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        kn2Var.w.setVisibility(4);
                    }
                    kn2Var.y = null;
                    break;
                }
                break;
            case 23:
                pt2 pt2Var = (pt2) obj;
                if (pt2Var.x != null && (radialProgressView3 = pt2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        pt2Var.w.setVisibility(4);
                    }
                    pt2Var.x = null;
                    break;
                }
                break;
            case 24:
                ew2 ew2Var = (ew2) obj;
                AnimatorSet animatorSet4 = ew2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ew2Var.W = null;
                    if (!this.b) {
                        ew2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 25:
                if (this.b) {
                    ((h33) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 26:
                j43 j43Var = (j43) obj;
                o59 o59Var = j43Var.n;
                j43Var.k();
                j43Var.l();
                boolean z7 = this.b;
                j43Var.a(z7);
                j43Var.m.invalidateOutline();
                j43Var.j = z7 ? 1.0f : 0.0f;
                if (z7) {
                    j43Var.k = true;
                    j43Var.a.invalidate();
                }
                o59Var.setCustomEmojiEnterProgress(Utilities.i(j43Var.j, 1.0f, 0.0f));
                if (!z7) {
                    o59Var.setImportantForAccessibility(0);
                    o59Var.setSkipDraw(false);
                    j43Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = j43Var.z;
                    o59Var.setCustomEmojiReactionsBackground((b3 == 4 || b3 == 5) ? false : true);
                }
                j43Var.D = false;
                break;
            case 27:
                gh3 gh3Var = (gh3) obj;
                gh3Var.h0 = this.b ? 1.0f : 0.0f;
                gh3Var.b();
                break;
            case 28:
                ez3 ez3Var = (ez3) obj;
                hz3 hz3Var = ez3Var.R;
                if (hz3Var.a0 && !ez3Var.h) {
                    if (!this.b && !ez3Var.n) {
                        ez3Var.setBackground(null);
                        break;
                    } else if (ez3Var.getBackground() == null) {
                        ez3Var.setBackground(eve.W(hz3Var.k(), 8, 8));
                        break;
                    }
                }
                break;
            default:
                vf4 vf4Var = (vf4) obj;
                vf4Var.s = this.b ? 1.0f : 0.0f;
                vf4Var.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((gh3) this.c).performHapticFeedback(3);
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

    public a8(q92 q92Var) {
        this.a = (byte) 16;
        this.c = q92Var;
    }
}
