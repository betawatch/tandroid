// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class si4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public si4(View view) {
        this.a = (byte) 7;
        this.c = view;
        this.b = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                mk4 mk4Var = (mk4) obj;
                AnimatorSet animatorSet = mk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mk4Var.l1 = null;
                    break;
                }
                break;
            case 6:
                ((ki5) obj).h = null;
                break;
            case 8:
                py5 py5Var = (py5) obj;
                AnimatorSet animatorSet2 = py5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    py5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                xf8 xf8Var = (xf8) obj;
                AnimatorSet animatorSet3 = xf8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    xf8Var.L = null;
                    break;
                }
                break;
            case 21:
                eh8 eh8Var = (eh8) obj;
                if (animator.equals(eh8Var.l0)) {
                    eh8Var.l0 = null;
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
        oj1 oj1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ti4 ti4Var = (ti4) obj;
                ti4Var.s = z ? 1.0f : 0.0f;
                ti4Var.invalidate();
                break;
            case 1:
                mk4 mk4Var = (mk4) obj;
                AnimatorSet animatorSet = mk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        mk4Var.m1.setVisibility(4);
                    }
                    mk4Var.l1 = null;
                    break;
                }
                break;
            case 2:
                vq4 vq4Var = (vq4) obj;
                vq4Var.n = z ? 1.0f : 0.0f;
                vq4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((mx4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                xe5 xe5Var = (xe5) obj;
                xe5Var.F4 = null;
                xe5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : bm.M(20.0f));
                break;
            case 5:
                fg5 fg5Var = (fg5) obj;
                dg5 dg5Var = fg5Var.a;
                if (!fg5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    fg5Var.d0 = f;
                    fg5Var.W.setPinnedProgress(f);
                    dg5Var.setScaleX(1.0f - (fg5Var.d0 * 0.6f));
                    dg5Var.setScaleY(1.0f - (fg5Var.d0 * 0.6f));
                    if (fg5Var.Y) {
                        fg5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                ki5 ki5Var = (ki5) obj;
                if (ki5Var.h != null && (oj1Var = ki5Var.f) != null) {
                    if (z) {
                        oj1Var.setVisibility(4);
                    } else {
                        ki5Var.n.setVisibility(4);
                    }
                    ki5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                py5 py5Var = (py5) obj;
                AnimatorSet animatorSet2 = py5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        py5Var.O1.setVisibility(4);
                    }
                    py5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                az5 az5Var = (az5) obj;
                az5Var.X1 = z ? 1.0f : 0.0f;
                az5Var.b.invalidate();
                if (!z) {
                    az5Var.L1.setVisibility(8);
                    break;
                }
                break;
            case 10:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                if (z) {
                    limitPreviewView.k0 = false;
                }
                Runnable runnable = limitPreviewView.l0;
                if (runnable != null) {
                    bm.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 11:
                wc8 wc8Var = (wc8) obj;
                wc8Var.c.setAlpha(z ? 0.0f : 1.0f);
                wc8Var.a.setAlpha(z ? 0.0f : 0.5f);
                wc8Var.invalidate();
                break;
            case 12:
                nn6 nn6Var = (nn6) obj;
                if (!z) {
                    nn6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = nn6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    nn6Var.M = null;
                    break;
                }
                break;
            case 13:
                rb7 rb7Var = (rb7) obj;
                if (rb7Var.getParent() != null) {
                    ((ViewGroup) rb7Var.getParent()).removeView(rb7Var);
                }
                ut1 ut1Var = (ut1) rb7Var;
                ta7 ta7Var = ut1Var.I.x5;
                if (ta7Var != null) {
                    ta7Var.x = null;
                }
                if (z) {
                    bm.g3(new tt1(ut1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                lb7 lb7Var = (lb7) obj;
                lb7Var.Q = null;
                lb7Var.g(z, false);
                break;
            case 15:
                aj7 aj7Var = (aj7) obj;
                aj7Var.e = z ? 1.0f : 0.0f;
                aj7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    aj7Var.c[i].setTranslationX(bm.X1(aj7Var.e, 0, -bm.M(62.0f)));
                    aj7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    aj7Var.c[i].setAlpha(bm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, aj7Var.e));
                    aj7Var.d[i].setTranslationX(bm.X1(aj7Var.e, 0, -bm.M(62.0f)));
                    aj7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    aj7Var.d[i].setAlpha(bm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, aj7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((mp7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                y48 y48Var = (y48) obj;
                if (!z) {
                    y48Var.z1.setVisibility(8);
                    y48Var.z1.k();
                    break;
                }
                break;
            case 18:
                if (!z) {
                    ((PasscodeActivity) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 19:
                b78 b78Var = (b78) obj;
                TextView textView = b78Var.x;
                b6 b6Var = b78Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, f2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, f2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, f2));
                textView.setScaleX(bm.U1(1.0f, 0.9f, f2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, f2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, f2));
                b78Var.s.setAlpha(bm.U1(0.0f, 1.0f, f2));
                break;
            case 20:
                xf8 xf8Var = (xf8) obj;
                AnimatorSet animatorSet4 = xf8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    xf8Var.L = null;
                    if (!z) {
                        xf8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                eh8 eh8Var = (eh8) obj;
                if (animator.equals(eh8Var.l0)) {
                    if (!z) {
                        eh8Var.a0.setVisibility(4);
                        eh8Var.b0.setVisibility(4);
                    }
                    eh8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                pm8 pm8Var = (pm8) obj;
                ((io2) pm8Var).E.n1.e();
                if (z) {
                    pm8Var.x.accept(Integer.valueOf(pm8Var.s));
                }
                if (pm8Var.getParent() != null) {
                    ((ViewGroup) pm8Var.getParent()).removeView(pm8Var);
                    break;
                }
                break;
            case 23:
                ((kq8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                ps8 ps8Var = (ps8) obj;
                ps8Var.P = z ? 1.0f : 0.0f;
                ps8Var.f.invalidate();
                ns8 ns8Var = ps8Var.h;
                if (ns8Var != null) {
                    ns8Var.invalidate();
                    break;
                }
                break;
            case 25:
                g09 g09Var = (g09) obj;
                ProfileActivity profileActivity = g09Var.n;
                if (g09Var.h) {
                    eua euaVar = profileActivity.U0;
                    if (euaVar != null) {
                        euaVar.setClickable(false);
                    }
                } else {
                    g09Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.s4(false);
                break;
            case 26:
                s59 s59Var = (s59) obj;
                if (!z) {
                    s59Var.f.setVisibility(8);
                    break;
                } else {
                    s59Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((jl9) obj).r.setVisibility(8);
                    break;
                }
                break;
            case 28:
                m4a m4aVar = (m4a) obj;
                if (animator == m4aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    m4aVar.G = f3;
                    m4aVar.setShown(f3);
                    if (!z) {
                        m4aVar.setVisibility(8);
                    }
                    m4aVar.b(true);
                    break;
                }
                break;
            default:
                h6a h6aVar = (h6a) obj;
                h6aVar.w = z ? 1.0f : 0.0f;
                if (h6aVar.T) {
                    h6aVar.O.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = this.b;
        switch (b) {
            case 12:
                if (z) {
                    ((nn6) obj).W.setVisibility(0);
                    break;
                }
                break;
            case 18:
                if (z) {
                    ((PasscodeActivity) obj).w.setVisibility(0);
                    break;
                }
                break;
            case 25:
                g09 g09Var = (g09) obj;
                ProfileActivity profileActivity = g09Var.n;
                eua euaVar = profileActivity.U0;
                if (euaVar != null && !z) {
                    euaVar.setClickable(true);
                }
                profileActivity.h4(true);
                g09Var.setVisibility(0);
                profileActivity.s4(false);
                break;
            case 26:
                s59 s59Var = (s59) obj;
                ImageView imageView = s59Var.c;
                mi2 mi2Var = s59Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    mi2Var.setAlpha(0.0f);
                    mi2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ si4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public si4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
