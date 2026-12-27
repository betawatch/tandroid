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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class op4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public op4(View view) {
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
                pp4 pp4Var = (pp4) obj;
                AnimatorSet animatorSet = pp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pp4Var.o1 = null;
                    break;
                }
                break;
            case 5:
                ((yo5) obj).h = null;
                break;
            case 7:
                q56 q56Var = (q56) obj;
                AnimatorSet animatorSet2 = q56Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q56Var.Q1 = null;
                    break;
                }
                break;
            case 19:
                un8 un8Var = (un8) obj;
                AnimatorSet animatorSet3 = un8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    un8Var.Q = null;
                    break;
                }
                break;
            case 20:
                bp8 bp8Var = (bp8) obj;
                if (animator.equals(bp8Var.o0)) {
                    bp8Var.o0 = null;
                    break;
                }
                break;
            case 29:
                ((jta) obj).n = null;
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
        al1 al1Var;
        xn5 xn5Var;
        byte b = this.a;
        Object[] objArr = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                pp4 pp4Var = (pp4) obj;
                AnimatorSet animatorSet = pp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        pp4Var.p1.setVisibility(4);
                    }
                    pp4Var.o1 = null;
                    break;
                }
                break;
            case 1:
                cw4 cw4Var = (cw4) obj;
                cw4Var.n = z ? 1.0f : 0.0f;
                cw4Var.invalidate();
                break;
            case 2:
                if (!z) {
                    ((b35) obj).M.setVisibility(8);
                    break;
                }
                break;
            case 3:
                nl5 nl5Var = (nl5) obj;
                nl5Var.I4 = null;
                nl5Var.G1.getSubtitleTextView().setTranslationY(z ? 0.0f : an.M(20.0f));
                break;
            case 4:
                um5 um5Var = (um5) obj;
                sm5 sm5Var = um5Var.a;
                if (!um5Var.K) {
                    f = z ? 1.0f : 0.0f;
                    um5Var.g0 = f;
                    um5Var.Z.setPinnedProgress(f);
                    sm5Var.setScaleX(1.0f - (um5Var.g0 * 0.6f));
                    sm5Var.setScaleY(1.0f - (um5Var.g0 * 0.6f));
                    if (um5Var.b0) {
                        um5Var.j();
                        break;
                    }
                }
                break;
            case 5:
                yo5 yo5Var = (yo5) obj;
                if (yo5Var.h != null && (al1Var = yo5Var.f) != null) {
                    if (z) {
                        al1Var.setVisibility(4);
                    } else {
                        yo5Var.n.setVisibility(4);
                    }
                    yo5Var.h = null;
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 7:
                q56 q56Var = (q56) obj;
                AnimatorSet animatorSet2 = q56Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        q56Var.R1.setVisibility(4);
                    }
                    q56Var.Q1 = null;
                    break;
                }
                break;
            case 8:
                a66 a66Var = (a66) obj;
                a66Var.a2 = z ? 1.0f : 0.0f;
                a66Var.b.invalidate();
                if (!z) {
                    a66Var.O1.setVisibility(8);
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
                tk8 tk8Var = (tk8) obj;
                tk8Var.c.setAlpha(z ? 0.0f : 1.0f);
                tk8Var.a.setAlpha(z ? 0.0f : 0.5f);
                tk8Var.invalidate();
                break;
            case 11:
                vu6 vu6Var = (vu6) obj;
                if (!z) {
                    vu6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = vu6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    vu6Var.P = null;
                    break;
                }
                break;
            case 12:
                ji7 ji7Var = (ji7) obj;
                if (ji7Var.getParent() != null) {
                    ((ViewGroup) ji7Var.getParent()).removeView(ji7Var);
                }
                zu1 zu1Var = (zu1) ji7Var;
                lh7 lh7Var = zu1Var.L.C5;
                if (lh7Var != null) {
                    lh7Var.x = null;
                }
                if (z) {
                    an.i3(new yu1(zu1Var, objArr == true ? 1 : 0), 15L);
                    break;
                }
                break;
            case 13:
                di7 di7Var = (di7) obj;
                di7Var.T = null;
                di7Var.g(z, false);
                break;
            case 14:
                zp7 zp7Var = (zp7) obj;
                zp7Var.e = z ? 1.0f : 0.0f;
                zp7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    zp7Var.c[i].setTranslationX(an.Y1(zp7Var.e, 0, -an.M(62.0f)));
                    zp7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    zp7Var.c[i].setAlpha(an.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, zp7Var.e));
                    zp7Var.d[i].setTranslationX(an.Y1(zp7Var.e, 0, -an.M(62.0f)));
                    zp7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    zp7Var.d[i].setAlpha(an.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, zp7Var.e));
                    i++;
                }
                break;
            case 15:
                if (!z) {
                    ((tw7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 16:
                sc8 sc8Var = (sc8) obj;
                if (!z) {
                    sc8Var.F1.setVisibility(8);
                    sc8Var.F1.k();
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
                ve8 ve8Var = (ve8) obj;
                TextView textView = ve8Var.x;
                b6 b6Var = ve8Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(an.V1(0.8f, 1.0f, f2));
                b6Var.setScaleY(an.V1(0.8f, 1.0f, f2));
                b6Var.setAlpha(an.V1(0.0f, 1.0f, f2));
                textView.setScaleX(an.V1(1.0f, 0.9f, f2));
                textView.setScaleY(an.V1(1.0f, 0.9f, f2));
                textView.setAlpha(an.V1(1.0f, 0.0f, f2));
                ve8Var.s.setAlpha(an.V1(0.0f, 1.0f, f2));
                break;
            case 19:
                un8 un8Var = (un8) obj;
                AnimatorSet animatorSet4 = un8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    un8Var.Q = null;
                    if (!z) {
                        un8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 20:
                bp8 bp8Var = (bp8) obj;
                if (animator.equals(bp8Var.o0)) {
                    if (!z) {
                        bp8Var.d0.setVisibility(4);
                        bp8Var.e0.setVisibility(4);
                    }
                    bp8Var.o0 = null;
                    break;
                }
                break;
            case 21:
                ju8 ju8Var = (ju8) obj;
                ((sq2) ju8Var).H.q1.e();
                if (z) {
                    ju8Var.x.accept(Integer.valueOf(ju8Var.s));
                }
                if (ju8Var.getParent() != null) {
                    ((ViewGroup) ju8Var.getParent()).removeView(ju8Var);
                    break;
                }
                break;
            case 22:
                ((fy8) obj).I = z ? 1.0f : 0.0f;
                break;
            case 23:
                n09 n09Var = (n09) obj;
                n09Var.U = z ? 1.0f : 0.0f;
                n09Var.n.invalidate();
                l09 l09Var = n09Var.r;
                if (l09Var != null) {
                    l09Var.invalidate();
                    break;
                }
                break;
            case 24:
                f89 f89Var = (f89) obj;
                ProfileActivity profileActivity = f89Var.n;
                if (f89Var.h) {
                    v3b v3bVar = profileActivity.X0;
                    if (v3bVar != null) {
                        v3bVar.setClickable(false);
                    }
                } else {
                    f89Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                break;
            case 25:
                wd9 wd9Var = (wd9) obj;
                if (z) {
                    wd9Var.c.setVisibility(8);
                    break;
                } else {
                    wd9Var.f.setVisibility(8);
                    break;
                }
            case 26:
                nda ndaVar = (nda) obj;
                if (animator == ndaVar.K) {
                    float f3 = z ? 1.0f : 0.0f;
                    ndaVar.J = f3;
                    ndaVar.setShown(f3);
                    if (!z) {
                        ndaVar.setVisibility(8);
                    }
                    ndaVar.b(true);
                    break;
                }
                break;
            case 27:
                jfa jfaVar = (jfa) obj;
                jfaVar.w = z ? 1.0f : 0.0f;
                if (jfaVar.W) {
                    jfaVar.R.invalidate();
                    break;
                }
                break;
            case 28:
                lia liaVar = (lia) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = liaVar.w;
                f = z ? 1.0f : 0.0f;
                liaVar.P = f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(c93.g.getInterpolation(liaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = an.s(liaVar.P, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setTranslationY((1.0f - s) * an.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setAlpha(s);
                }
                liaVar.R = null;
                break;
            default:
                jta jtaVar = (jta) obj;
                if (jtaVar.n != null && (xn5Var = jtaVar.r) != null) {
                    if (!z) {
                        xn5Var.setVisibility(4);
                    }
                    jtaVar.n = null;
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
                    ((vu6) obj).Z.setVisibility(0);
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
                f89 f89Var = (f89) obj;
                ProfileActivity profileActivity = f89Var.n;
                v3b v3bVar = profileActivity.X0;
                if (v3bVar != null && !z) {
                    v3bVar.setClickable(true);
                }
                profileActivity.u4(true);
                f89Var.setVisibility(0);
                profileActivity.F4(false);
                break;
            case 25:
                wd9 wd9Var = (wd9) obj;
                ImageView imageView = wd9Var.c;
                vk2 vk2Var = wd9Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    vk2Var.setAlpha(0.0f);
                    vk2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ op4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public op4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
