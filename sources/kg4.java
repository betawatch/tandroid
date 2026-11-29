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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public kg4(View view) {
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
                gi4 gi4Var = (gi4) obj;
                AnimatorSet animatorSet = gi4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    gi4Var.p1 = null;
                    break;
                }
                break;
            case 6:
                ((re5) obj).h = null;
                break;
            case 8:
                wu5 wu5Var = (wu5) obj;
                AnimatorSet animatorSet2 = wu5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    wu5Var.R1 = null;
                    break;
                }
                break;
            case 20:
                ma8 ma8Var = (ma8) obj;
                AnimatorSet animatorSet3 = ma8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ma8Var.L = null;
                    break;
                }
                break;
            case 21:
                sb8 sb8Var = (sb8) obj;
                if (animator.equals(sb8Var.l0)) {
                    sb8Var.l0 = null;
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
        dj1 dj1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                lg4 lg4Var = (lg4) obj;
                lg4Var.s = z ? 1.0f : 0.0f;
                lg4Var.invalidate();
                break;
            case 1:
                gi4 gi4Var = (gi4) obj;
                AnimatorSet animatorSet = gi4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        gi4Var.q1.setVisibility(4);
                    }
                    gi4Var.p1 = null;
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
                db5 db5Var = (db5) obj;
                db5Var.J4 = null;
                db5Var.H1.getSubtitleTextView().setTranslationY(z ? 0.0f : hm.L(20.0f));
                break;
            case 5:
                mc5 mc5Var = (mc5) obj;
                kc5 kc5Var = mc5Var.a;
                if (!mc5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    mc5Var.d0 = f;
                    mc5Var.W.setPinnedProgress(f);
                    kc5Var.setScaleX(1.0f - (mc5Var.d0 * 0.6f));
                    kc5Var.setScaleY(1.0f - (mc5Var.d0 * 0.6f));
                    if (mc5Var.Y) {
                        mc5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                re5 re5Var = (re5) obj;
                if (re5Var.h != null && (dj1Var = re5Var.f) != null) {
                    if (z) {
                        dj1Var.setVisibility(4);
                    } else {
                        re5Var.n.setVisibility(4);
                    }
                    re5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                wu5 wu5Var = (wu5) obj;
                AnimatorSet animatorSet2 = wu5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        wu5Var.S1.setVisibility(4);
                    }
                    wu5Var.R1 = null;
                    break;
                }
                break;
            case 9:
                gv5 gv5Var = (gv5) obj;
                gv5Var.b2 = z ? 1.0f : 0.0f;
                gv5Var.b.invalidate();
                if (!z) {
                    gv5Var.P1.setVisibility(8);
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
                    hm.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 11:
                k78 k78Var = (k78) obj;
                k78Var.c.setAlpha(z ? 0.0f : 1.0f);
                k78Var.a.setAlpha(z ? 0.0f : 0.5f);
                k78Var.invalidate();
                break;
            case 12:
                rj6 rj6Var = (rj6) obj;
                if (!z) {
                    rj6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = rj6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    rj6Var.M = null;
                    break;
                }
                break;
            case 13:
                t77 t77Var = (t77) obj;
                if (t77Var.getParent() != null) {
                    ((ViewGroup) t77Var.getParent()).removeView(t77Var);
                }
                kt1 kt1Var = (kt1) t77Var;
                w67 w67Var = kt1Var.I.x5;
                if (w67Var != null) {
                    w67Var.x = null;
                }
                if (z) {
                    hm.d3(new jt1(kt1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                n77 n77Var = (n77) obj;
                n77Var.Q = null;
                n77Var.g(z, false);
                break;
            case 15:
                bf7 bf7Var = (bf7) obj;
                bf7Var.e = z ? 1.0f : 0.0f;
                bf7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    bf7Var.c[i].setTranslationX(hm.U1(bf7Var.e, 0, -hm.L(62.0f)));
                    bf7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    bf7Var.c[i].setAlpha(hm.R1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, bf7Var.e));
                    bf7Var.d[i].setTranslationX(hm.U1(bf7Var.e, 0, -hm.L(62.0f)));
                    bf7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    bf7Var.d[i].setAlpha(hm.R1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, bf7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((rl7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                mz7 mz7Var = (mz7) obj;
                if (!z) {
                    mz7Var.P1.setVisibility(8);
                    mz7Var.P1.k();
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
                o18 o18Var = (o18) obj;
                TextView textView = o18Var.x;
                b6 b6Var = o18Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(hm.R1(0.8f, 1.0f, f2));
                b6Var.setScaleY(hm.R1(0.8f, 1.0f, f2));
                b6Var.setAlpha(hm.R1(0.0f, 1.0f, f2));
                textView.setScaleX(hm.R1(1.0f, 0.9f, f2));
                textView.setScaleY(hm.R1(1.0f, 0.9f, f2));
                textView.setAlpha(hm.R1(1.0f, 0.0f, f2));
                o18Var.s.setAlpha(hm.R1(0.0f, 1.0f, f2));
                break;
            case 20:
                ma8 ma8Var = (ma8) obj;
                AnimatorSet animatorSet4 = ma8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ma8Var.L = null;
                    if (!z) {
                        ma8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                sb8 sb8Var = (sb8) obj;
                if (animator.equals(sb8Var.l0)) {
                    if (!z) {
                        sb8Var.a0.setVisibility(4);
                        sb8Var.b0.setVisibility(4);
                    }
                    sb8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                zg8 zg8Var = (zg8) obj;
                ((pn2) zg8Var).E.r1.e();
                if (z) {
                    zg8Var.x.accept(Integer.valueOf(zg8Var.s));
                }
                if (zg8Var.getParent() != null) {
                    ((ViewGroup) zg8Var.getParent()).removeView(zg8Var);
                    break;
                }
                break;
            case 23:
                ((vk8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                an8 an8Var = (an8) obj;
                an8Var.P = z ? 1.0f : 0.0f;
                an8Var.f.invalidate();
                ym8 ym8Var = an8Var.h;
                if (ym8Var != null) {
                    ym8Var.invalidate();
                    break;
                }
                break;
            case 25:
                nu8 nu8Var = (nu8) obj;
                ProfileActivity profileActivity = nu8Var.n;
                if (nu8Var.h) {
                    moa moaVar = profileActivity.U0;
                    if (moaVar != null) {
                        moaVar.setClickable(false);
                    }
                } else {
                    nu8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.e7;
                profileActivity.l4(false);
                break;
            case 26:
                wz8 wz8Var = (wz8) obj;
                if (!z) {
                    wz8Var.f.setVisibility(8);
                    break;
                } else {
                    wz8Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((hg9) obj).x.setVisibility(8);
                    break;
                }
                break;
            case 28:
                iz9 iz9Var = (iz9) obj;
                if (animator == iz9Var.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    iz9Var.G = f3;
                    iz9Var.setShown(f3);
                    if (!z) {
                        iz9Var.setVisibility(8);
                    }
                    iz9Var.b(true);
                    break;
                }
                break;
            default:
                d1a d1aVar = (d1a) obj;
                d1aVar.w = z ? 1.0f : 0.0f;
                if (d1aVar.T) {
                    d1aVar.O.invalidate();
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
                    ((rj6) obj).W.setVisibility(0);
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
                nu8 nu8Var = (nu8) obj;
                ProfileActivity profileActivity = nu8Var.n;
                moa moaVar = profileActivity.U0;
                if (moaVar != null && !z) {
                    moaVar.setClickable(true);
                }
                profileActivity.a4(true);
                nu8Var.setVisibility(0);
                profileActivity.l4(false);
                break;
            case 26:
                wz8 wz8Var = (wz8) obj;
                ImageView imageView = wz8Var.c;
                vh2 vh2Var = wz8Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    vh2Var.setAlpha(0.0f);
                    vh2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ kg4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public kg4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
