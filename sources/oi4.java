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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oi4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public oi4(View view) {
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
                ik4 ik4Var = (ik4) obj;
                AnimatorSet animatorSet = ik4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ik4Var.l1 = null;
                    break;
                }
                break;
            case 6:
                ((gh5) obj).h = null;
                break;
            case 8:
                lx5 lx5Var = (lx5) obj;
                AnimatorSet animatorSet2 = lx5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    lx5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                se8 se8Var = (se8) obj;
                AnimatorSet animatorSet3 = se8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    se8Var.L = null;
                    break;
                }
                break;
            case 21:
                zf8 zf8Var = (zf8) obj;
                if (animator.equals(zf8Var.l0)) {
                    zf8Var.l0 = null;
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
        kj1 kj1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                pi4 pi4Var = (pi4) obj;
                pi4Var.s = z ? 1.0f : 0.0f;
                pi4Var.invalidate();
                break;
            case 1:
                ik4 ik4Var = (ik4) obj;
                AnimatorSet animatorSet = ik4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        ik4Var.m1.setVisibility(4);
                    }
                    ik4Var.l1 = null;
                    break;
                }
                break;
            case 2:
                pq4 pq4Var = (pq4) obj;
                pq4Var.n = z ? 1.0f : 0.0f;
                pq4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((hx4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                td5 td5Var = (td5) obj;
                td5Var.F4 = null;
                td5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : ul.M(20.0f));
                break;
            case 5:
                af5 af5Var = (af5) obj;
                ye5 ye5Var = af5Var.a;
                if (!af5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    af5Var.d0 = f;
                    af5Var.W.setPinnedProgress(f);
                    ye5Var.setScaleX(1.0f - (af5Var.d0 * 0.6f));
                    ye5Var.setScaleY(1.0f - (af5Var.d0 * 0.6f));
                    if (af5Var.Y) {
                        af5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                gh5 gh5Var = (gh5) obj;
                if (gh5Var.h != null && (kj1Var = gh5Var.f) != null) {
                    if (z) {
                        kj1Var.setVisibility(4);
                    } else {
                        gh5Var.n.setVisibility(4);
                    }
                    gh5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                lx5 lx5Var = (lx5) obj;
                AnimatorSet animatorSet2 = lx5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        lx5Var.O1.setVisibility(4);
                    }
                    lx5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                vx5 vx5Var = (vx5) obj;
                vx5Var.X1 = z ? 1.0f : 0.0f;
                vx5Var.b.invalidate();
                if (!z) {
                    vx5Var.L1.setVisibility(8);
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
                    ul.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 11:
                rb8 rb8Var = (rb8) obj;
                rb8Var.c.setAlpha(z ? 0.0f : 1.0f);
                rb8Var.a.setAlpha(z ? 0.0f : 0.5f);
                rb8Var.invalidate();
                break;
            case 12:
                im6 im6Var = (im6) obj;
                if (!z) {
                    im6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = im6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    im6Var.M = null;
                    break;
                }
                break;
            case 13:
                ma7 ma7Var = (ma7) obj;
                if (ma7Var.getParent() != null) {
                    ((ViewGroup) ma7Var.getParent()).removeView(ma7Var);
                }
                qt1 qt1Var = (qt1) ma7Var;
                o97 o97Var = qt1Var.I.x5;
                if (o97Var != null) {
                    o97Var.x = null;
                }
                if (z) {
                    ul.f3(new pt1(qt1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                ga7 ga7Var = (ga7) obj;
                ga7Var.Q = null;
                ga7Var.g(z, false);
                break;
            case 15:
                th7 th7Var = (th7) obj;
                th7Var.e = z ? 1.0f : 0.0f;
                th7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    th7Var.c[i].setTranslationX(ul.W1(th7Var.e, 0, -ul.M(62.0f)));
                    th7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    th7Var.c[i].setAlpha(ul.T1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, th7Var.e));
                    th7Var.d[i].setTranslationX(ul.W1(th7Var.e, 0, -ul.M(62.0f)));
                    th7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    th7Var.d[i].setAlpha(ul.T1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, th7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((fo7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                q38 q38Var = (q38) obj;
                if (!z) {
                    q38Var.z1.setVisibility(8);
                    q38Var.z1.k();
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
                v58 v58Var = (v58) obj;
                TextView textView = v58Var.x;
                b6 b6Var = v58Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(ul.T1(0.8f, 1.0f, f2));
                b6Var.setScaleY(ul.T1(0.8f, 1.0f, f2));
                b6Var.setAlpha(ul.T1(0.0f, 1.0f, f2));
                textView.setScaleX(ul.T1(1.0f, 0.9f, f2));
                textView.setScaleY(ul.T1(1.0f, 0.9f, f2));
                textView.setAlpha(ul.T1(1.0f, 0.0f, f2));
                v58Var.s.setAlpha(ul.T1(0.0f, 1.0f, f2));
                break;
            case 20:
                se8 se8Var = (se8) obj;
                AnimatorSet animatorSet4 = se8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    se8Var.L = null;
                    if (!z) {
                        se8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                zf8 zf8Var = (zf8) obj;
                if (animator.equals(zf8Var.l0)) {
                    if (!z) {
                        zf8Var.a0.setVisibility(4);
                        zf8Var.b0.setVisibility(4);
                    }
                    zf8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                il8 il8Var = (il8) obj;
                ((do2) il8Var).E.n1.e();
                if (z) {
                    il8Var.x.accept(Integer.valueOf(il8Var.s));
                }
                if (il8Var.getParent() != null) {
                    ((ViewGroup) il8Var.getParent()).removeView(il8Var);
                    break;
                }
                break;
            case 23:
                ((fp8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                kr8 kr8Var = (kr8) obj;
                kr8Var.P = z ? 1.0f : 0.0f;
                kr8Var.f.invalidate();
                ir8 ir8Var = kr8Var.h;
                if (ir8Var != null) {
                    ir8Var.invalidate();
                    break;
                }
                break;
            case 25:
                xy8 xy8Var = (xy8) obj;
                ProfileActivity profileActivity = xy8Var.n;
                if (xy8Var.h) {
                    hta htaVar = profileActivity.U0;
                    if (htaVar != null) {
                        htaVar.setClickable(false);
                    }
                } else {
                    xy8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.s4(false);
                break;
            case 26:
                i49 i49Var = (i49) obj;
                if (!z) {
                    i49Var.f.setVisibility(8);
                    break;
                } else {
                    i49Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((pk9) obj).x.setVisibility(8);
                    break;
                }
                break;
            case 28:
                r3a r3aVar = (r3a) obj;
                if (animator == r3aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    r3aVar.G = f3;
                    r3aVar.setShown(f3);
                    if (!z) {
                        r3aVar.setVisibility(8);
                    }
                    r3aVar.b(true);
                    break;
                }
                break;
            default:
                n5a n5aVar = (n5a) obj;
                n5aVar.w = z ? 1.0f : 0.0f;
                if (n5aVar.T) {
                    n5aVar.O.invalidate();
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
                    ((im6) obj).W.setVisibility(0);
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
                xy8 xy8Var = (xy8) obj;
                ProfileActivity profileActivity = xy8Var.n;
                hta htaVar = profileActivity.U0;
                if (htaVar != null && !z) {
                    htaVar.setClickable(true);
                }
                profileActivity.h4(true);
                xy8Var.setVisibility(0);
                profileActivity.s4(false);
                break;
            case 26:
                i49 i49Var = (i49) obj;
                ImageView imageView = i49Var.c;
                ii2 ii2Var = i49Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    ii2Var.setAlpha(0.0f);
                    ii2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ oi4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public oi4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
