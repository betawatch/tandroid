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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ri4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public ri4(View view) {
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
                ((ji5) obj).h = null;
                break;
            case 8:
                ny5 ny5Var = (ny5) obj;
                AnimatorSet animatorSet2 = ny5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ny5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                of8 of8Var = (of8) obj;
                AnimatorSet animatorSet3 = of8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    of8Var.L = null;
                    break;
                }
                break;
            case 21:
                vg8 vg8Var = (vg8) obj;
                if (animator.equals(vg8Var.l0)) {
                    vg8Var.l0 = null;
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
        lj1 lj1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                si4 si4Var = (si4) obj;
                si4Var.s = z ? 1.0f : 0.0f;
                si4Var.invalidate();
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
                tq4 tq4Var = (tq4) obj;
                tq4Var.n = z ? 1.0f : 0.0f;
                tq4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((kx4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                xe5 xe5Var = (xe5) obj;
                xe5Var.F4 = null;
                xe5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : am.M(20.0f));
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
                ji5 ji5Var = (ji5) obj;
                if (ji5Var.h != null && (lj1Var = ji5Var.f) != null) {
                    if (z) {
                        lj1Var.setVisibility(4);
                    } else {
                        ji5Var.n.setVisibility(4);
                    }
                    ji5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                ny5 ny5Var = (ny5) obj;
                AnimatorSet animatorSet2 = ny5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ny5Var.O1.setVisibility(4);
                    }
                    ny5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                yy5 yy5Var = (yy5) obj;
                yy5Var.X1 = z ? 1.0f : 0.0f;
                yy5Var.b.invalidate();
                if (!z) {
                    yy5Var.L1.setVisibility(8);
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
                    am.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 11:
                nc8 nc8Var = (nc8) obj;
                nc8Var.c.setAlpha(z ? 0.0f : 1.0f);
                nc8Var.a.setAlpha(z ? 0.0f : 0.5f);
                nc8Var.invalidate();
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
                eb7 eb7Var = (eb7) obj;
                if (eb7Var.getParent() != null) {
                    ((ViewGroup) eb7Var.getParent()).removeView(eb7Var);
                }
                rt1 rt1Var = (rt1) eb7Var;
                ga7 ga7Var = rt1Var.I.x5;
                if (ga7Var != null) {
                    ga7Var.x = null;
                }
                if (z) {
                    am.g3(new qt1(rt1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                ya7 ya7Var = (ya7) obj;
                ya7Var.Q = null;
                ya7Var.g(z, false);
                break;
            case 15:
                oi7 oi7Var = (oi7) obj;
                oi7Var.e = z ? 1.0f : 0.0f;
                oi7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    oi7Var.c[i].setTranslationX(am.X1(oi7Var.e, 0, -am.M(62.0f)));
                    oi7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    oi7Var.c[i].setAlpha(am.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, oi7Var.e));
                    oi7Var.d[i].setTranslationX(am.X1(oi7Var.e, 0, -am.M(62.0f)));
                    oi7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    oi7Var.d[i].setAlpha(am.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, oi7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((zo7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                m48 m48Var = (m48) obj;
                if (!z) {
                    m48Var.z1.setVisibility(8);
                    m48Var.z1.k();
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
                q68 q68Var = (q68) obj;
                TextView textView = q68Var.x;
                b6 b6Var = q68Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(am.U1(0.8f, 1.0f, f2));
                b6Var.setScaleY(am.U1(0.8f, 1.0f, f2));
                b6Var.setAlpha(am.U1(0.0f, 1.0f, f2));
                textView.setScaleX(am.U1(1.0f, 0.9f, f2));
                textView.setScaleY(am.U1(1.0f, 0.9f, f2));
                textView.setAlpha(am.U1(1.0f, 0.0f, f2));
                q68Var.s.setAlpha(am.U1(0.0f, 1.0f, f2));
                break;
            case 20:
                of8 of8Var = (of8) obj;
                AnimatorSet animatorSet4 = of8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    of8Var.L = null;
                    if (!z) {
                        of8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                vg8 vg8Var = (vg8) obj;
                if (animator.equals(vg8Var.l0)) {
                    if (!z) {
                        vg8Var.a0.setVisibility(4);
                        vg8Var.b0.setVisibility(4);
                    }
                    vg8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                fm8 fm8Var = (fm8) obj;
                ((io2) fm8Var).E.n1.e();
                if (z) {
                    fm8Var.x.accept(Integer.valueOf(fm8Var.s));
                }
                if (fm8Var.getParent() != null) {
                    ((ViewGroup) fm8Var.getParent()).removeView(fm8Var);
                    break;
                }
                break;
            case 23:
                ((aq8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                fs8 fs8Var = (fs8) obj;
                fs8Var.P = z ? 1.0f : 0.0f;
                fs8Var.f.invalidate();
                ds8 ds8Var = fs8Var.h;
                if (ds8Var != null) {
                    ds8Var.invalidate();
                    break;
                }
                break;
            case 25:
                wz8 wz8Var = (wz8) obj;
                ProfileActivity profileActivity = wz8Var.n;
                if (wz8Var.h) {
                    xta xtaVar = profileActivity.U0;
                    if (xtaVar != null) {
                        xtaVar.setClickable(false);
                    }
                } else {
                    wz8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
                break;
            case 26:
                i59 i59Var = (i59) obj;
                if (!z) {
                    i59Var.f.setVisibility(8);
                    break;
                } else {
                    i59Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((bl9) obj).r.setVisibility(8);
                    break;
                }
                break;
            case 28:
                d4a d4aVar = (d4a) obj;
                if (animator == d4aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    d4aVar.G = f3;
                    d4aVar.setShown(f3);
                    if (!z) {
                        d4aVar.setVisibility(8);
                    }
                    d4aVar.b(true);
                    break;
                }
                break;
            default:
                z5a z5aVar = (z5a) obj;
                z5aVar.w = z ? 1.0f : 0.0f;
                if (z5aVar.T) {
                    z5aVar.O.invalidate();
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
                wz8 wz8Var = (wz8) obj;
                ProfileActivity profileActivity = wz8Var.n;
                xta xtaVar = profileActivity.U0;
                if (xtaVar != null && !z) {
                    xtaVar.setClickable(true);
                }
                profileActivity.i4(true);
                wz8Var.setVisibility(0);
                profileActivity.t4(false);
                break;
            case 26:
                i59 i59Var = (i59) obj;
                ImageView imageView = i59Var.c;
                mi2 mi2Var = i59Var.f;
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

    public /* synthetic */ ri4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ri4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
