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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pp4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public pp4(View view) {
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
                qp4 qp4Var = (qp4) obj;
                AnimatorSet animatorSet = qp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qp4Var.o1 = null;
                    break;
                }
                break;
            case 5:
                ((ap5) obj).h = null;
                break;
            case 7:
                s56 s56Var = (s56) obj;
                AnimatorSet animatorSet2 = s56Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    s56Var.Q1 = null;
                    break;
                }
                break;
            case 19:
                uo8 uo8Var = (uo8) obj;
                AnimatorSet animatorSet3 = uo8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    uo8Var.Q = null;
                    break;
                }
                break;
            case 20:
                bq8 bq8Var = (bq8) obj;
                if (animator.equals(bq8Var.o0)) {
                    bq8Var.o0 = null;
                    break;
                }
                break;
            case 29:
                ((jua) obj).n = null;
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
        bl1 bl1Var;
        zn5 zn5Var;
        byte b = this.a;
        Object[] objArr = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                qp4 qp4Var = (qp4) obj;
                AnimatorSet animatorSet = qp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        qp4Var.p1.setVisibility(4);
                    }
                    qp4Var.o1 = null;
                    break;
                }
                break;
            case 1:
                dw4 dw4Var = (dw4) obj;
                dw4Var.n = z ? 1.0f : 0.0f;
                dw4Var.invalidate();
                break;
            case 2:
                if (!z) {
                    ((c35) obj).M.setVisibility(8);
                    break;
                }
                break;
            case 3:
                pl5 pl5Var = (pl5) obj;
                pl5Var.I4 = null;
                pl5Var.G1.getSubtitleTextView().setTranslationY(z ? 0.0f : an.M(20.0f));
                break;
            case 4:
                wm5 wm5Var = (wm5) obj;
                um5 um5Var = wm5Var.a;
                if (!wm5Var.K) {
                    f = z ? 1.0f : 0.0f;
                    wm5Var.g0 = f;
                    wm5Var.Z.setPinnedProgress(f);
                    um5Var.setScaleX(1.0f - (wm5Var.g0 * 0.6f));
                    um5Var.setScaleY(1.0f - (wm5Var.g0 * 0.6f));
                    if (wm5Var.b0) {
                        wm5Var.j();
                        break;
                    }
                }
                break;
            case 5:
                ap5 ap5Var = (ap5) obj;
                if (ap5Var.h != null && (bl1Var = ap5Var.f) != null) {
                    if (z) {
                        bl1Var.setVisibility(4);
                    } else {
                        ap5Var.n.setVisibility(4);
                    }
                    ap5Var.h = null;
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 7:
                s56 s56Var = (s56) obj;
                AnimatorSet animatorSet2 = s56Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        s56Var.R1.setVisibility(4);
                    }
                    s56Var.Q1 = null;
                    break;
                }
                break;
            case 8:
                c66 c66Var = (c66) obj;
                c66Var.a2 = z ? 1.0f : 0.0f;
                c66Var.b.invalidate();
                if (!z) {
                    c66Var.O1.setVisibility(8);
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
                    an.r(runnable);
                    limitPreviewView.o0.run();
                    break;
                }
                break;
            case 10:
                tl8 tl8Var = (tl8) obj;
                tl8Var.c.setAlpha(z ? 0.0f : 1.0f);
                tl8Var.a.setAlpha(z ? 0.0f : 0.5f);
                tl8Var.invalidate();
                break;
            case 11:
                xu6 xu6Var = (xu6) obj;
                if (!z) {
                    xu6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = xu6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    xu6Var.P = null;
                    break;
                }
                break;
            case 12:
                xi7 xi7Var = (xi7) obj;
                if (xi7Var.getParent() != null) {
                    ((ViewGroup) xi7Var.getParent()).removeView(xi7Var);
                }
                av1 av1Var = (av1) xi7Var;
                zh7 zh7Var = av1Var.L.C5;
                if (zh7Var != null) {
                    zh7Var.x = null;
                }
                if (z) {
                    an.i3(new zu1(av1Var, objArr == true ? 1 : 0), 15L);
                    break;
                }
                break;
            case 13:
                ri7 ri7Var = (ri7) obj;
                ri7Var.T = null;
                ri7Var.g(z, false);
                break;
            case 14:
                nq7 nq7Var = (nq7) obj;
                nq7Var.e = z ? 1.0f : 0.0f;
                nq7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    nq7Var.c[i].setTranslationX(an.Y1(nq7Var.e, 0, -an.M(62.0f)));
                    nq7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    nq7Var.c[i].setAlpha(an.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, nq7Var.e));
                    nq7Var.d[i].setTranslationX(an.Y1(nq7Var.e, 0, -an.M(62.0f)));
                    nq7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    nq7Var.d[i].setAlpha(an.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, nq7Var.e));
                    i++;
                }
                break;
            case 15:
                if (!z) {
                    ((hx7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 16:
                sd8 sd8Var = (sd8) obj;
                if (!z) {
                    sd8Var.F1.setVisibility(8);
                    sd8Var.F1.k();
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
                vf8 vf8Var = (vf8) obj;
                TextView textView = vf8Var.x;
                b6 b6Var = vf8Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(an.V1(0.8f, 1.0f, f2));
                b6Var.setScaleY(an.V1(0.8f, 1.0f, f2));
                b6Var.setAlpha(an.V1(0.0f, 1.0f, f2));
                textView.setScaleX(an.V1(1.0f, 0.9f, f2));
                textView.setScaleY(an.V1(1.0f, 0.9f, f2));
                textView.setAlpha(an.V1(1.0f, 0.0f, f2));
                vf8Var.s.setAlpha(an.V1(0.0f, 1.0f, f2));
                break;
            case 19:
                uo8 uo8Var = (uo8) obj;
                AnimatorSet animatorSet4 = uo8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    uo8Var.Q = null;
                    if (!z) {
                        uo8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 20:
                bq8 bq8Var = (bq8) obj;
                if (animator.equals(bq8Var.o0)) {
                    if (!z) {
                        bq8Var.d0.setVisibility(4);
                        bq8Var.e0.setVisibility(4);
                    }
                    bq8Var.o0 = null;
                    break;
                }
                break;
            case 21:
                jv8 jv8Var = (jv8) obj;
                ((tq2) jv8Var).H.q1.e();
                if (z) {
                    jv8Var.x.accept(Integer.valueOf(jv8Var.s));
                }
                if (jv8Var.getParent() != null) {
                    ((ViewGroup) jv8Var.getParent()).removeView(jv8Var);
                    break;
                }
                break;
            case 22:
                ((fz8) obj).I = z ? 1.0f : 0.0f;
                break;
            case 23:
                n19 n19Var = (n19) obj;
                n19Var.U = z ? 1.0f : 0.0f;
                n19Var.n.invalidate();
                l19 l19Var = n19Var.r;
                if (l19Var != null) {
                    l19Var.invalidate();
                    break;
                }
                break;
            case 24:
                e99 e99Var = (e99) obj;
                ProfileActivity profileActivity = e99Var.n;
                if (e99Var.h) {
                    u4b u4bVar = profileActivity.X0;
                    if (u4bVar != null) {
                        u4bVar.setClickable(false);
                    }
                } else {
                    e99Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                break;
            case 25:
                we9 we9Var = (we9) obj;
                if (z) {
                    we9Var.c.setVisibility(8);
                    break;
                } else {
                    we9Var.f.setVisibility(8);
                    break;
                }
            case 26:
                mea meaVar = (mea) obj;
                if (animator == meaVar.K) {
                    float f3 = z ? 1.0f : 0.0f;
                    meaVar.J = f3;
                    meaVar.setShown(f3);
                    if (!z) {
                        meaVar.setVisibility(8);
                    }
                    meaVar.b(true);
                    break;
                }
                break;
            case 27:
                iga igaVar = (iga) obj;
                igaVar.w = z ? 1.0f : 0.0f;
                if (igaVar.W) {
                    igaVar.R.invalidate();
                    break;
                }
                break;
            case 28:
                lja ljaVar = (lja) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ljaVar.w;
                f = z ? 1.0f : 0.0f;
                ljaVar.P = f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(d93.g.getInterpolation(ljaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = an.s(ljaVar.P, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setTranslationY((1.0f - s) * an.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setAlpha(s);
                }
                ljaVar.R = null;
                break;
            default:
                jua juaVar = (jua) obj;
                if (juaVar.n != null && (zn5Var = juaVar.r) != null) {
                    if (!z) {
                        zn5Var.setVisibility(4);
                    }
                    juaVar.n = null;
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
                    ((xu6) obj).Z.setVisibility(0);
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
                e99 e99Var = (e99) obj;
                ProfileActivity profileActivity = e99Var.n;
                u4b u4bVar = profileActivity.X0;
                if (u4bVar != null && !z) {
                    u4bVar.setClickable(true);
                }
                profileActivity.u4(true);
                e99Var.setVisibility(0);
                profileActivity.F4(false);
                break;
            case 25:
                we9 we9Var = (we9) obj;
                ImageView imageView = we9Var.c;
                wk2 wk2Var = we9Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    wk2Var.setAlpha(0.0f);
                    wk2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ pp4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public pp4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
