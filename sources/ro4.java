// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ro4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public ro4(View view) {
        this.a = (byte) 6;
        this.c = view;
        this.b = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                so4 so4Var = (so4) obj;
                AnimatorSet animatorSet = so4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    so4Var.o1 = null;
                    break;
                }
                break;
            case 5:
                ((co5) obj).h = null;
                break;
            case 7:
                r46 r46Var = (r46) obj;
                AnimatorSet animatorSet2 = r46Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    r46Var.Q1 = null;
                    break;
                }
                break;
            case 19:
                mn8 mn8Var = (mn8) obj;
                AnimatorSet animatorSet3 = mn8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    mn8Var.Q = null;
                    break;
                }
                break;
            case 20:
                so8 so8Var = (so8) obj;
                if (animator.equals(so8Var.o0)) {
                    so8Var.o0 = null;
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
        ik1 ik1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                so4 so4Var = (so4) obj;
                AnimatorSet animatorSet = so4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        so4Var.p1.setVisibility(4);
                    }
                    so4Var.o1 = null;
                    break;
                }
                break;
            case 1:
                fv4 fv4Var = (fv4) obj;
                fv4Var.n = z ? 1.0f : 0.0f;
                fv4Var.invalidate();
                break;
            case 2:
                if (!z) {
                    ((e25) obj).M.setVisibility(8);
                    break;
                }
                break;
            case 3:
                rk5 rk5Var = (rk5) obj;
                rk5Var.I4 = null;
                rk5Var.G1.getSubtitleTextView().setTranslationY(z ? 0.0f : cm.M(20.0f));
                break;
            case 4:
                yl5 yl5Var = (yl5) obj;
                wl5 wl5Var = yl5Var.a;
                if (!yl5Var.K) {
                    f = z ? 1.0f : 0.0f;
                    yl5Var.g0 = f;
                    yl5Var.Z.setPinnedProgress(f);
                    wl5Var.setScaleX(1.0f - (yl5Var.g0 * 0.6f));
                    wl5Var.setScaleY(1.0f - (yl5Var.g0 * 0.6f));
                    if (yl5Var.b0) {
                        yl5Var.j();
                        break;
                    }
                }
                break;
            case 5:
                co5 co5Var = (co5) obj;
                if (co5Var.h != null && (ik1Var = co5Var.f) != null) {
                    if (z) {
                        ik1Var.setVisibility(4);
                    } else {
                        co5Var.n.setVisibility(4);
                    }
                    co5Var.h = null;
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 7:
                r46 r46Var = (r46) obj;
                AnimatorSet animatorSet2 = r46Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        r46Var.R1.setVisibility(4);
                    }
                    r46Var.Q1 = null;
                    break;
                }
                break;
            case 8:
                c56 c56Var = (c56) obj;
                c56Var.a2 = z ? 1.0f : 0.0f;
                c56Var.b.invalidate();
                if (!z) {
                    c56Var.O1.setVisibility(8);
                    break;
                }
                break;
            case 9:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                if (z) {
                    limitPreviewView.n0 = false;
                }
                Runnable runnable = limitPreviewView.o0;
                if (runnable != null) {
                    cm.r(runnable);
                    limitPreviewView.o0.run();
                    break;
                }
                break;
            case 10:
                mk8 mk8Var = (mk8) obj;
                mk8Var.c.setAlpha(z ? 0.0f : 1.0f);
                mk8Var.a.setAlpha(z ? 0.0f : 0.5f);
                mk8Var.invalidate();
                break;
            case 11:
                ut6 ut6Var = (ut6) obj;
                if (!z) {
                    ut6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = ut6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ut6Var.P = null;
                    break;
                }
                break;
            case 12:
                vh7 vh7Var = (vh7) obj;
                if (vh7Var.getParent() != null) {
                    ((ViewGroup) vh7Var.getParent()).removeView(vh7Var);
                }
                ju1 ju1Var = (ju1) vh7Var;
                yg7 yg7Var = ju1Var.L.A5;
                if (yg7Var != null) {
                    yg7Var.x = null;
                }
                if (z) {
                    cm.g3(new iu1(ju1Var, b2), 15L);
                    break;
                }
                break;
            case 13:
                ph7 ph7Var = (ph7) obj;
                ph7Var.T = null;
                ph7Var.g(z, false);
                break;
            case 14:
                hp7 hp7Var = (hp7) obj;
                hp7Var.e = z ? 1.0f : 0.0f;
                hp7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    hp7Var.c[i].setTranslationX(cm.X1(hp7Var.e, 0, -cm.M(62.0f)));
                    hp7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    hp7Var.c[i].setAlpha(cm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, hp7Var.e));
                    hp7Var.d[i].setTranslationX(cm.X1(hp7Var.e, 0, -cm.M(62.0f)));
                    hp7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    hp7Var.d[i].setAlpha(cm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, hp7Var.e));
                    i++;
                }
                break;
            case 15:
                if (!z) {
                    ((aw7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 16:
                ic8 ic8Var = (ic8) obj;
                if (!z) {
                    ic8Var.D1.setVisibility(8);
                    ic8Var.D1.k();
                    break;
                }
                break;
            case 17:
                if (!z) {
                    ((PasscodeActivity) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 18:
                me8 me8Var = (me8) obj;
                TextView textView = me8Var.x;
                b6 b6Var = me8Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(cm.U1(0.8f, 1.0f, f2));
                b6Var.setScaleY(cm.U1(0.8f, 1.0f, f2));
                b6Var.setAlpha(cm.U1(0.0f, 1.0f, f2));
                textView.setScaleX(cm.U1(1.0f, 0.9f, f2));
                textView.setScaleY(cm.U1(1.0f, 0.9f, f2));
                textView.setAlpha(cm.U1(1.0f, 0.0f, f2));
                me8Var.s.setAlpha(cm.U1(0.0f, 1.0f, f2));
                break;
            case 19:
                mn8 mn8Var = (mn8) obj;
                AnimatorSet animatorSet4 = mn8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    mn8Var.Q = null;
                    if (!z) {
                        mn8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 20:
                so8 so8Var = (so8) obj;
                if (animator.equals(so8Var.o0)) {
                    if (!z) {
                        so8Var.d0.setVisibility(4);
                        so8Var.e0.setVisibility(4);
                    }
                    so8Var.o0 = null;
                    break;
                }
                break;
            case 21:
                bu8 bu8Var = (bu8) obj;
                ((yp2) bu8Var).H.q1.e();
                if (z) {
                    bu8Var.x.accept(Integer.valueOf(bu8Var.s));
                }
                if (bu8Var.getParent() != null) {
                    ((ViewGroup) bu8Var.getParent()).removeView(bu8Var);
                    break;
                }
                break;
            case 22:
                ((xx8) obj).I = z ? 1.0f : 0.0f;
                break;
            case 23:
                d09 d09Var = (d09) obj;
                d09Var.U = z ? 1.0f : 0.0f;
                d09Var.n.invalidate();
                b09 b09Var = d09Var.r;
                if (b09Var != null) {
                    b09Var.invalidate();
                    break;
                }
                break;
            case 24:
                w79 w79Var = (w79) obj;
                ProfileActivity profileActivity = w79Var.n;
                if (w79Var.h) {
                    g3b g3bVar = profileActivity.X0;
                    if (g3bVar != null) {
                        g3bVar.setClickable(false);
                    }
                } else {
                    w79Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.v7;
                profileActivity.A4(false);
                break;
            case 25:
                hd9 hd9Var = (hd9) obj;
                if (z) {
                    hd9Var.c.setVisibility(8);
                    break;
                } else {
                    hd9Var.f.setVisibility(8);
                    break;
                }
            case 26:
                if (!z) {
                    ((it9) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 27:
                fda fdaVar = (fda) obj;
                if (animator == fdaVar.K) {
                    float f3 = z ? 1.0f : 0.0f;
                    fdaVar.J = f3;
                    fdaVar.setShown(f3);
                    if (!z) {
                        fdaVar.setVisibility(8);
                    }
                    fdaVar.b(true);
                    break;
                }
                break;
            case 28:
                zea zeaVar = (zea) obj;
                zeaVar.w = z ? 1.0f : 0.0f;
                if (zeaVar.W) {
                    zeaVar.R.invalidate();
                    break;
                }
                break;
            default:
                eia eiaVar = (eia) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = eiaVar.w;
                f = z ? 1.0f : 0.0f;
                eiaVar.P = f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(i83.g.getInterpolation(eiaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = cm.s(eiaVar.P, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setTranslationY((1.0f - s) * cm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setAlpha(s);
                }
                eiaVar.R = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = this.b;
        switch (b) {
            case 11:
                if (z) {
                    ((ut6) obj).Z.setVisibility(0);
                    break;
                }
                break;
            case 17:
                if (z) {
                    ((PasscodeActivity) obj).w.setVisibility(0);
                    break;
                }
                break;
            case 24:
                w79 w79Var = (w79) obj;
                ProfileActivity profileActivity = w79Var.n;
                g3b g3bVar = profileActivity.X0;
                if (g3bVar != null && !z) {
                    g3bVar.setClickable(true);
                }
                profileActivity.p4(true);
                w79Var.setVisibility(0);
                profileActivity.A4(false);
                break;
            case 25:
                hd9 hd9Var = (hd9) obj;
                ImageView imageView = hd9Var.c;
                ck2 ck2Var = hd9Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    ck2Var.setAlpha(0.0f);
                    ck2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ ro4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ro4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
