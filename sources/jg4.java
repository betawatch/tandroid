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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public jg4(View view) {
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
                ei4 ei4Var = (ei4) obj;
                AnimatorSet animatorSet = ei4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ei4Var.p1 = null;
                    break;
                }
                break;
            case 6:
                ((ze5) obj).h = null;
                break;
            case 8:
                ev5 ev5Var = (ev5) obj;
                AnimatorSet animatorSet2 = ev5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ev5Var.R1 = null;
                    break;
                }
                break;
            case 20:
                ib8 ib8Var = (ib8) obj;
                AnimatorSet animatorSet3 = ib8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ib8Var.L = null;
                    break;
                }
                break;
            case 21:
                qc8 qc8Var = (qc8) obj;
                if (animator.equals(qc8Var.l0)) {
                    qc8Var.l0 = null;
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
        fi1 fi1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                kg4 kg4Var = (kg4) obj;
                kg4Var.s = z ? 1.0f : 0.0f;
                kg4Var.invalidate();
                break;
            case 1:
                ei4 ei4Var = (ei4) obj;
                AnimatorSet animatorSet = ei4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        ei4Var.q1.setVisibility(4);
                    }
                    ei4Var.p1 = null;
                    break;
                }
                break;
            case 2:
                oo4 oo4Var = (oo4) obj;
                oo4Var.n = z ? 1.0f : 0.0f;
                oo4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((cv4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                lb5 lb5Var = (lb5) obj;
                lb5Var.J4 = null;
                lb5Var.H1.getSubtitleTextView().setTranslationY(z ? 0.0f : hl.M(20.0f));
                break;
            case 5:
                tc5 tc5Var = (tc5) obj;
                rc5 rc5Var = tc5Var.a;
                if (!tc5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    tc5Var.d0 = f;
                    tc5Var.W.setPinnedProgress(f);
                    rc5Var.setScaleX(1.0f - (tc5Var.d0 * 0.6f));
                    rc5Var.setScaleY(1.0f - (tc5Var.d0 * 0.6f));
                    if (tc5Var.Y) {
                        tc5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                ze5 ze5Var = (ze5) obj;
                if (ze5Var.h != null && (fi1Var = ze5Var.f) != null) {
                    if (z) {
                        fi1Var.setVisibility(4);
                    } else {
                        ze5Var.n.setVisibility(4);
                    }
                    ze5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                ev5 ev5Var = (ev5) obj;
                AnimatorSet animatorSet2 = ev5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ev5Var.S1.setVisibility(4);
                    }
                    ev5Var.R1 = null;
                    break;
                }
                break;
            case 9:
                ov5 ov5Var = (ov5) obj;
                ov5Var.b2 = z ? 1.0f : 0.0f;
                ov5Var.b.invalidate();
                if (!z) {
                    ov5Var.P1.setVisibility(8);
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
                    hl.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 11:
                h88 h88Var = (h88) obj;
                h88Var.c.setAlpha(z ? 0.0f : 1.0f);
                h88Var.a.setAlpha(z ? 0.0f : 0.5f);
                h88Var.invalidate();
                break;
            case 12:
                ak6 ak6Var = (ak6) obj;
                if (!z) {
                    ak6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = ak6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ak6Var.M = null;
                    break;
                }
                break;
            case 13:
                b87 b87Var = (b87) obj;
                if (b87Var.getParent() != null) {
                    ((ViewGroup) b87Var.getParent()).removeView(b87Var);
                }
                ms1 ms1Var = (ms1) b87Var;
                e77 e77Var = ms1Var.I.x5;
                if (e77Var != null) {
                    e77Var.x = null;
                }
                if (z) {
                    hl.e3(new ls1(ms1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                v77 v77Var = (v77) obj;
                v77Var.Q = null;
                v77Var.g(z, false);
                break;
            case 15:
                hf7 hf7Var = (hf7) obj;
                hf7Var.e = z ? 1.0f : 0.0f;
                hf7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    hf7Var.c[i].setTranslationX(hl.V1(hf7Var.e, 0, -hl.M(62.0f)));
                    hf7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    hf7Var.c[i].setAlpha(hl.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, hf7Var.e));
                    hf7Var.d[i].setTranslationX(hl.V1(hf7Var.e, 0, -hl.M(62.0f)));
                    hf7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    hf7Var.d[i].setAlpha(hl.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, hf7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((yl7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                h08 h08Var = (h08) obj;
                if (!z) {
                    h08Var.P1.setVisibility(8);
                    h08Var.P1.k();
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
                k28 k28Var = (k28) obj;
                TextView textView = k28Var.x;
                b6 b6Var = k28Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(hl.S1(0.8f, 1.0f, f2));
                b6Var.setScaleY(hl.S1(0.8f, 1.0f, f2));
                b6Var.setAlpha(hl.S1(0.0f, 1.0f, f2));
                textView.setScaleX(hl.S1(1.0f, 0.9f, f2));
                textView.setScaleY(hl.S1(1.0f, 0.9f, f2));
                textView.setAlpha(hl.S1(1.0f, 0.0f, f2));
                k28Var.s.setAlpha(hl.S1(0.0f, 1.0f, f2));
                break;
            case 20:
                ib8 ib8Var = (ib8) obj;
                AnimatorSet animatorSet4 = ib8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ib8Var.L = null;
                    if (!z) {
                        ib8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                qc8 qc8Var = (qc8) obj;
                if (animator.equals(qc8Var.l0)) {
                    if (!z) {
                        qc8Var.a0.setVisibility(4);
                        qc8Var.b0.setVisibility(4);
                    }
                    qc8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                yh8 yh8Var = (yh8) obj;
                ((sm2) yh8Var).E.r1.e();
                if (z) {
                    yh8Var.x.accept(Integer.valueOf(yh8Var.s));
                }
                if (yh8Var.getParent() != null) {
                    ((ViewGroup) yh8Var.getParent()).removeView(yh8Var);
                    break;
                }
                break;
            case 23:
                ((ul8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                zn8 zn8Var = (zn8) obj;
                zn8Var.P = z ? 1.0f : 0.0f;
                zn8Var.f.invalidate();
                xn8 xn8Var = zn8Var.h;
                if (xn8Var != null) {
                    xn8Var.invalidate();
                    break;
                }
                break;
            case 25:
                nv8 nv8Var = (nv8) obj;
                ProfileActivity profileActivity = nv8Var.n;
                if (nv8Var.h) {
                    kpa kpaVar = profileActivity.U0;
                    if (kpaVar != null) {
                        kpaVar.setClickable(false);
                    }
                } else {
                    nv8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.h4(false);
                break;
            case 26:
                w09 w09Var = (w09) obj;
                if (!z) {
                    w09Var.f.setVisibility(8);
                    break;
                } else {
                    w09Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((eh9) obj).x.setVisibility(8);
                    break;
                }
                break;
            case 28:
                g0a g0aVar = (g0a) obj;
                if (animator == g0aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    g0aVar.G = f3;
                    g0aVar.setShown(f3);
                    if (!z) {
                        g0aVar.setVisibility(8);
                    }
                    g0aVar.b(true);
                    break;
                }
                break;
            default:
                c2a c2aVar = (c2a) obj;
                c2aVar.w = z ? 1.0f : 0.0f;
                if (c2aVar.T) {
                    c2aVar.O.invalidate();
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
                    ((ak6) obj).W.setVisibility(0);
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
                nv8 nv8Var = (nv8) obj;
                ProfileActivity profileActivity = nv8Var.n;
                kpa kpaVar = profileActivity.U0;
                if (kpaVar != null && !z) {
                    kpaVar.setClickable(true);
                }
                profileActivity.W3(true);
                nv8Var.setVisibility(0);
                profileActivity.h4(false);
                break;
            case 26:
                w09 w09Var = (w09) obj;
                ImageView imageView = w09Var.c;
                yg2 yg2Var = w09Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    yg2Var.setAlpha(0.0f);
                    yg2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ jg4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public jg4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
