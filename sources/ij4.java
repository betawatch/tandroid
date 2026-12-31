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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ij4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public ij4(View view) {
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
                jj4 jj4Var = (jj4) obj;
                AnimatorSet animatorSet = jj4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jj4Var.o1 = null;
                    break;
                }
                break;
            case 5:
                ((qg5) obj).h = null;
                break;
            case 7:
                qw5 qw5Var = (qw5) obj;
                AnimatorSet animatorSet2 = qw5Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qw5Var.Q1 = null;
                    break;
                }
                break;
            case 19:
                id8 id8Var = (id8) obj;
                AnimatorSet animatorSet3 = id8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    id8Var.Q = null;
                    break;
                }
                break;
            case 20:
                pe8 pe8Var = (pe8) obj;
                if (animator.equals(pe8Var.o0)) {
                    pe8Var.o0 = null;
                    break;
                }
                break;
            case 29:
                ((jfa) obj).n = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        aj1 aj1Var;
        rf5 rf5Var;
        byte b = this.a;
        Object[] objArr = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                jj4 jj4Var = (jj4) obj;
                AnimatorSet animatorSet = jj4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        jj4Var.p1.setVisibility(4);
                    }
                    jj4Var.o1 = null;
                    break;
                }
                break;
            case 1:
                rp4 rp4Var = (rp4) obj;
                rp4Var.n = z ? 1.0f : 0.0f;
                rp4Var.invalidate();
                break;
            case 2:
                if (!z) {
                    ((nw4) obj).M.setVisibility(8);
                    break;
                }
                break;
            case 3:
                rd5 rd5Var = (rd5) obj;
                rd5Var.I4 = null;
                rd5Var.G1.getSubtitleTextView().setTranslationY(z ? 0.0f : pm.M(20.0f));
                break;
            case 4:
                we5 we5Var = (we5) obj;
                ue5 ue5Var = we5Var.a;
                if (!we5Var.K) {
                    f = z ? 1.0f : 0.0f;
                    we5Var.g0 = f;
                    we5Var.Z.setPinnedProgress(f);
                    ue5Var.setScaleX(1.0f - (we5Var.g0 * 0.6f));
                    ue5Var.setScaleY(1.0f - (we5Var.g0 * 0.6f));
                    if (we5Var.b0) {
                        we5Var.j();
                        break;
                    }
                }
                break;
            case 5:
                qg5 qg5Var = (qg5) obj;
                if (qg5Var.h != null && (aj1Var = qg5Var.f) != null) {
                    if (z) {
                        aj1Var.setVisibility(4);
                    } else {
                        qg5Var.n.setVisibility(4);
                    }
                    qg5Var.h = null;
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 7:
                qw5 qw5Var = (qw5) obj;
                AnimatorSet animatorSet2 = qw5Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        qw5Var.R1.setVisibility(4);
                    }
                    qw5Var.Q1 = null;
                    break;
                }
                break;
            case 8:
                zw5 zw5Var = (zw5) obj;
                zw5Var.a2 = z ? 1.0f : 0.0f;
                zw5Var.b.invalidate();
                if (!z) {
                    zw5Var.O1.setVisibility(8);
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
                    pm.r(runnable);
                    limitPreviewView.o0.run();
                    break;
                }
                break;
            case 10:
                ra8 ra8Var = (ra8) obj;
                ra8Var.c.setAlpha(z ? 0.0f : 1.0f);
                ra8Var.a.setAlpha(z ? 0.0f : 0.5f);
                ra8Var.invalidate();
                break;
            case 11:
                tl6 tl6Var = (tl6) obj;
                if (!z) {
                    tl6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = tl6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    tl6Var.P = null;
                    break;
                }
                break;
            case 12:
                y87 y87Var = (y87) obj;
                if (y87Var.getParent() != null) {
                    ((ViewGroup) y87Var.getParent()).removeView(y87Var);
                }
                qs1 qs1Var = (qs1) y87Var;
                d87 d87Var = qs1Var.L.C5;
                if (d87Var != null) {
                    d87Var.x = null;
                }
                if (z) {
                    pm.i3(new ps1(qs1Var, objArr == true ? 1 : 0), 15L);
                    break;
                }
                break;
            case 13:
                s87 s87Var = (s87) obj;
                s87Var.T = null;
                s87Var.g(z, false);
                break;
            case 14:
                jg7 jg7Var = (jg7) obj;
                jg7Var.e = z ? 1.0f : 0.0f;
                jg7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    jg7Var.c[i].setTranslationX(pm.Y1(jg7Var.e, 0, -pm.M(62.0f)));
                    jg7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    jg7Var.c[i].setAlpha(pm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, jg7Var.e));
                    jg7Var.d[i].setTranslationX(pm.Y1(jg7Var.e, 0, -pm.M(62.0f)));
                    jg7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    jg7Var.d[i].setAlpha(pm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, jg7Var.e));
                    i++;
                }
                break;
            case 15:
                if (!z) {
                    ((dn7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 16:
                g38 g38Var = (g38) obj;
                if (!z) {
                    g38Var.F1.setVisibility(8);
                    g38Var.F1.k();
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
                g58 g58Var = (g58) obj;
                TextView textView = g58Var.x;
                c6 c6Var = g58Var.e;
                float f2 = z ? 1.0f : 0.0f;
                c6Var.setScaleX(pm.V1(0.8f, 1.0f, f2));
                c6Var.setScaleY(pm.V1(0.8f, 1.0f, f2));
                c6Var.setAlpha(pm.V1(0.0f, 1.0f, f2));
                textView.setScaleX(pm.V1(1.0f, 0.9f, f2));
                textView.setScaleY(pm.V1(1.0f, 0.9f, f2));
                textView.setAlpha(pm.V1(1.0f, 0.0f, f2));
                g58Var.s.setAlpha(pm.V1(0.0f, 1.0f, f2));
                break;
            case 19:
                id8 id8Var = (id8) obj;
                AnimatorSet animatorSet4 = id8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    id8Var.Q = null;
                    if (!z) {
                        id8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 20:
                pe8 pe8Var = (pe8) obj;
                if (animator.equals(pe8Var.o0)) {
                    if (!z) {
                        pe8Var.d0.setVisibility(4);
                        pe8Var.e0.setVisibility(4);
                    }
                    pe8Var.o0 = null;
                    break;
                }
                break;
            case 21:
                xj8 xj8Var = (xj8) obj;
                ((rm2) xj8Var).H.q1.e();
                if (z) {
                    xj8Var.x.accept(Integer.valueOf(xj8Var.s));
                }
                if (xj8Var.getParent() != null) {
                    ((ViewGroup) xj8Var.getParent()).removeView(xj8Var);
                    break;
                }
                break;
            case 22:
                ((sn8) obj).I = z ? 1.0f : 0.0f;
                break;
            case 23:
                xp8 xp8Var = (xp8) obj;
                xp8Var.U = z ? 1.0f : 0.0f;
                xp8Var.n.invalidate();
                vp8 vp8Var = xp8Var.r;
                if (vp8Var != null) {
                    vp8Var.invalidate();
                    break;
                }
                break;
            case 24:
                yw8 yw8Var = (yw8) obj;
                ProfileActivity profileActivity = yw8Var.n;
                if (yw8Var.h) {
                    woa woaVar = profileActivity.X0;
                    if (woaVar != null) {
                        woaVar.setClickable(false);
                    }
                } else {
                    yw8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                break;
            case 25:
                g29 g29Var = (g29) obj;
                if (z) {
                    g29Var.c.setVisibility(8);
                    break;
                } else {
                    g29Var.f.setVisibility(8);
                    break;
                }
            case 26:
                n0a n0aVar = (n0a) obj;
                if (animator == n0aVar.K) {
                    float f3 = z ? 1.0f : 0.0f;
                    n0aVar.J = f3;
                    n0aVar.setShown(f3);
                    if (!z) {
                        n0aVar.setVisibility(8);
                    }
                    n0aVar.b(true);
                    break;
                }
                break;
            case 27:
                i2a i2aVar = (i2a) obj;
                i2aVar.w = z ? 1.0f : 0.0f;
                if (i2aVar.W) {
                    i2aVar.R.invalidate();
                    break;
                }
                break;
            case 28:
                m5a m5aVar = (m5a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = m5aVar.w;
                f = z ? 1.0f : 0.0f;
                m5aVar.P = f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(t43.g.getInterpolation(m5aVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = pm.s(m5aVar.P, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setTranslationY((1.0f - s) * pm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setAlpha(s);
                }
                m5aVar.R = null;
                break;
            default:
                jfa jfaVar = (jfa) obj;
                if (jfaVar.n != null && (rf5Var = jfaVar.r) != null) {
                    if (!z) {
                        rf5Var.setVisibility(4);
                    }
                    jfaVar.n = null;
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
            case 11:
                if (z) {
                    ((tl6) obj).Z.setVisibility(0);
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
                yw8 yw8Var = (yw8) obj;
                ProfileActivity profileActivity = yw8Var.n;
                woa woaVar = profileActivity.X0;
                if (woaVar != null && !z) {
                    woaVar.setClickable(true);
                }
                profileActivity.u4(true);
                yw8Var.setVisibility(0);
                profileActivity.F4(false);
                break;
            case 25:
                g29 g29Var = (g29) obj;
                ImageView imageView = g29Var.c;
                xg2 xg2Var = g29Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    xg2Var.setAlpha(0.0f);
                    xg2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ ij4(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ij4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
