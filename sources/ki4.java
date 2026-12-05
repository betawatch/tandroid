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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ki4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public ki4(View view) {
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
                gk4 gk4Var = (gk4) obj;
                AnimatorSet animatorSet = gk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    gk4Var.l1 = null;
                    break;
                }
                break;
            case 6:
                ((ah5) obj).h = null;
                break;
            case 8:
                gx5 gx5Var = (gx5) obj;
                AnimatorSet animatorSet2 = gx5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    gx5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                le8 le8Var = (le8) obj;
                AnimatorSet animatorSet3 = le8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    le8Var.L = null;
                    break;
                }
                break;
            case 21:
                sf8 sf8Var = (sf8) obj;
                if (animator.equals(sf8Var.l0)) {
                    sf8Var.l0 = null;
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
        ej1 ej1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                li4 li4Var = (li4) obj;
                li4Var.s = z ? 1.0f : 0.0f;
                li4Var.invalidate();
                break;
            case 1:
                gk4 gk4Var = (gk4) obj;
                AnimatorSet animatorSet = gk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        gk4Var.m1.setVisibility(4);
                    }
                    gk4Var.l1 = null;
                    break;
                }
                break;
            case 2:
                nq4 nq4Var = (nq4) obj;
                nq4Var.n = z ? 1.0f : 0.0f;
                nq4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((cx4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                nd5 nd5Var = (nd5) obj;
                nd5Var.F4 = null;
                nd5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : pl.M(20.0f));
                break;
            case 5:
                ue5 ue5Var = (ue5) obj;
                se5 se5Var = ue5Var.a;
                if (!ue5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    ue5Var.d0 = f;
                    ue5Var.W.setPinnedProgress(f);
                    se5Var.setScaleX(1.0f - (ue5Var.d0 * 0.6f));
                    se5Var.setScaleY(1.0f - (ue5Var.d0 * 0.6f));
                    if (ue5Var.Y) {
                        ue5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                ah5 ah5Var = (ah5) obj;
                if (ah5Var.h != null && (ej1Var = ah5Var.f) != null) {
                    if (z) {
                        ej1Var.setVisibility(4);
                    } else {
                        ah5Var.n.setVisibility(4);
                    }
                    ah5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                gx5 gx5Var = (gx5) obj;
                AnimatorSet animatorSet2 = gx5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        gx5Var.O1.setVisibility(4);
                    }
                    gx5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                qx5 qx5Var = (qx5) obj;
                qx5Var.X1 = z ? 1.0f : 0.0f;
                qx5Var.b.invalidate();
                if (!z) {
                    qx5Var.L1.setVisibility(8);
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
                    pl.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 11:
                kb8 kb8Var = (kb8) obj;
                kb8Var.c.setAlpha(z ? 0.0f : 1.0f);
                kb8Var.a.setAlpha(z ? 0.0f : 0.5f);
                kb8Var.invalidate();
                break;
            case 12:
                dm6 dm6Var = (dm6) obj;
                if (!z) {
                    dm6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = dm6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    dm6Var.M = null;
                    break;
                }
                break;
            case 13:
                ga7 ga7Var = (ga7) obj;
                if (ga7Var.getParent() != null) {
                    ((ViewGroup) ga7Var.getParent()).removeView(ga7Var);
                }
                lt1 lt1Var = (lt1) ga7Var;
                i97 i97Var = lt1Var.I.x5;
                if (i97Var != null) {
                    i97Var.x = null;
                }
                if (z) {
                    pl.f3(new kt1(lt1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                aa7 aa7Var = (aa7) obj;
                aa7Var.Q = null;
                aa7Var.g(z, false);
                break;
            case 15:
                nh7 nh7Var = (nh7) obj;
                nh7Var.e = z ? 1.0f : 0.0f;
                nh7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    nh7Var.c[i].setTranslationX(pl.W1(nh7Var.e, 0, -pl.M(62.0f)));
                    nh7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    nh7Var.c[i].setAlpha(pl.T1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, nh7Var.e));
                    nh7Var.d[i].setTranslationX(pl.W1(nh7Var.e, 0, -pl.M(62.0f)));
                    nh7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    nh7Var.d[i].setAlpha(pl.T1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, nh7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((zn7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                j38 j38Var = (j38) obj;
                if (!z) {
                    j38Var.T1.setVisibility(8);
                    j38Var.T1.k();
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
                n58 n58Var = (n58) obj;
                TextView textView = n58Var.x;
                b6 b6Var = n58Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(pl.T1(0.8f, 1.0f, f2));
                b6Var.setScaleY(pl.T1(0.8f, 1.0f, f2));
                b6Var.setAlpha(pl.T1(0.0f, 1.0f, f2));
                textView.setScaleX(pl.T1(1.0f, 0.9f, f2));
                textView.setScaleY(pl.T1(1.0f, 0.9f, f2));
                textView.setAlpha(pl.T1(1.0f, 0.0f, f2));
                n58Var.s.setAlpha(pl.T1(0.0f, 1.0f, f2));
                break;
            case 20:
                le8 le8Var = (le8) obj;
                AnimatorSet animatorSet4 = le8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    le8Var.L = null;
                    if (!z) {
                        le8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                sf8 sf8Var = (sf8) obj;
                if (animator.equals(sf8Var.l0)) {
                    if (!z) {
                        sf8Var.a0.setVisibility(4);
                        sf8Var.b0.setVisibility(4);
                    }
                    sf8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                bl8 bl8Var = (bl8) obj;
                ((zn2) bl8Var).E.n1.e();
                if (z) {
                    bl8Var.x.accept(Integer.valueOf(bl8Var.s));
                }
                if (bl8Var.getParent() != null) {
                    ((ViewGroup) bl8Var.getParent()).removeView(bl8Var);
                    break;
                }
                break;
            case 23:
                ((xo8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                dr8 dr8Var = (dr8) obj;
                dr8Var.P = z ? 1.0f : 0.0f;
                dr8Var.f.invalidate();
                br8 br8Var = dr8Var.h;
                if (br8Var != null) {
                    br8Var.invalidate();
                    break;
                }
                break;
            case 25:
                oy8 oy8Var = (oy8) obj;
                ProfileActivity profileActivity = oy8Var.n;
                if (oy8Var.h) {
                    usa usaVar = profileActivity.U0;
                    if (usaVar != null) {
                        usaVar.setClickable(false);
                    }
                } else {
                    oy8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.a7;
                profileActivity.i4(false);
                break;
            case 26:
                z39 z39Var = (z39) obj;
                if (!z) {
                    z39Var.f.setVisibility(8);
                    break;
                } else {
                    z39Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((ek9) obj).x.setVisibility(8);
                    break;
                }
                break;
            case 28:
                g3a g3aVar = (g3a) obj;
                if (animator == g3aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    g3aVar.G = f3;
                    g3aVar.setShown(f3);
                    if (!z) {
                        g3aVar.setVisibility(8);
                    }
                    g3aVar.b(true);
                    break;
                }
                break;
            default:
                d5a d5aVar = (d5a) obj;
                d5aVar.w = z ? 1.0f : 0.0f;
                if (d5aVar.T) {
                    d5aVar.O.invalidate();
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
                    ((dm6) obj).W.setVisibility(0);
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
                oy8 oy8Var = (oy8) obj;
                ProfileActivity profileActivity = oy8Var.n;
                usa usaVar = profileActivity.U0;
                if (usaVar != null && !z) {
                    usaVar.setClickable(true);
                }
                profileActivity.X3(true);
                oy8Var.setVisibility(0);
                profileActivity.i4(false);
                break;
            case 26:
                z39 z39Var = (z39) obj;
                ImageView imageView = z39Var.c;
                di2 di2Var = z39Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    di2Var.setAlpha(0.0f);
                    di2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ ki4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ki4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
