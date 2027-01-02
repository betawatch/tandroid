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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ph4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public ph4(View view) {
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
                qh4 qh4Var = (qh4) obj;
                AnimatorSet animatorSet = qh4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qh4Var.o1 = null;
                    break;
                }
                break;
            case 5:
                ((ue5) obj).h = null;
                break;
            case 7:
                ou5 ou5Var = (ou5) obj;
                AnimatorSet animatorSet2 = ou5Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ou5Var.Q1 = null;
                    break;
                }
                break;
            case 19:
                qa8 qa8Var = (qa8) obj;
                AnimatorSet animatorSet3 = qa8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qa8Var.Q = null;
                    break;
                }
                break;
            case 20:
                wb8 wb8Var = (wb8) obj;
                if (animator.equals(wb8Var.o0)) {
                    wb8Var.o0 = null;
                    break;
                }
                break;
            case 29:
                ((xaa) obj).n = null;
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
        ti1 ti1Var;
        vd5 vd5Var;
        byte b = this.a;
        Object[] objArr = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                qh4 qh4Var = (qh4) obj;
                AnimatorSet animatorSet = qh4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        qh4Var.p1.setVisibility(4);
                    }
                    qh4Var.o1 = null;
                    break;
                }
                break;
            case 1:
                xn4 xn4Var = (xn4) obj;
                xn4Var.n = z ? 1.0f : 0.0f;
                xn4Var.invalidate();
                break;
            case 2:
                if (!z) {
                    ((tu4) obj).M.setVisibility(8);
                    break;
                }
                break;
            case 3:
                vb5 vb5Var = (vb5) obj;
                vb5Var.I4 = null;
                vb5Var.G1.getSubtitleTextView().setTranslationY(z ? 0.0f : pm.M(20.0f));
                break;
            case 4:
                ad5 ad5Var = (ad5) obj;
                yc5 yc5Var = ad5Var.a;
                if (!ad5Var.K) {
                    f = z ? 1.0f : 0.0f;
                    ad5Var.g0 = f;
                    ad5Var.Z.setPinnedProgress(f);
                    yc5Var.setScaleX(1.0f - (ad5Var.g0 * 0.6f));
                    yc5Var.setScaleY(1.0f - (ad5Var.g0 * 0.6f));
                    if (ad5Var.b0) {
                        ad5Var.j();
                        break;
                    }
                }
                break;
            case 5:
                ue5 ue5Var = (ue5) obj;
                if (ue5Var.h != null && (ti1Var = ue5Var.f) != null) {
                    if (z) {
                        ti1Var.setVisibility(4);
                    } else {
                        ue5Var.n.setVisibility(4);
                    }
                    ue5Var.h = null;
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 7:
                ou5 ou5Var = (ou5) obj;
                AnimatorSet animatorSet2 = ou5Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ou5Var.R1.setVisibility(4);
                    }
                    ou5Var.Q1 = null;
                    break;
                }
                break;
            case 8:
                xu5 xu5Var = (xu5) obj;
                xu5Var.a2 = z ? 1.0f : 0.0f;
                xu5Var.b.invalidate();
                if (!z) {
                    xu5Var.O1.setVisibility(8);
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
                y78 y78Var = (y78) obj;
                y78Var.c.setAlpha(z ? 0.0f : 1.0f);
                y78Var.a.setAlpha(z ? 0.0f : 0.5f);
                y78Var.invalidate();
                break;
            case 11:
                pj6 pj6Var = (pj6) obj;
                if (!z) {
                    pj6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = pj6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    pj6Var.P = null;
                    break;
                }
                break;
            case 12:
                k67 k67Var = (k67) obj;
                if (k67Var.getParent() != null) {
                    ((ViewGroup) k67Var.getParent()).removeView(k67Var);
                }
                hs1 hs1Var = (hs1) k67Var;
                r57 r57Var = hs1Var.L.C5;
                if (r57Var != null) {
                    r57Var.x = null;
                }
                if (z) {
                    pm.i3(new gs1(hs1Var, objArr == true ? 1 : 0), 15L);
                    break;
                }
                break;
            case 13:
                f67 f67Var = (f67) obj;
                f67Var.T = null;
                f67Var.g(z, false);
                break;
            case 14:
                ud7 ud7Var = (ud7) obj;
                ud7Var.e = z ? 1.0f : 0.0f;
                ud7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    ud7Var.c[i].setTranslationX(pm.Y1(ud7Var.e, 0, -pm.M(62.0f)));
                    ud7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    ud7Var.c[i].setAlpha(pm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, ud7Var.e));
                    ud7Var.d[i].setTranslationX(pm.Y1(ud7Var.e, 0, -pm.M(62.0f)));
                    ud7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    ud7Var.d[i].setAlpha(pm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, ud7Var.e));
                    i++;
                }
                break;
            case 15:
                if (!z) {
                    ((ok7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 16:
                q08 q08Var = (q08) obj;
                if (!z) {
                    q08Var.F1.setVisibility(8);
                    q08Var.F1.k();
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
                q28 q28Var = (q28) obj;
                TextView textView = q28Var.x;
                c6 c6Var = q28Var.e;
                float f2 = z ? 1.0f : 0.0f;
                c6Var.setScaleX(pm.V1(0.8f, 1.0f, f2));
                c6Var.setScaleY(pm.V1(0.8f, 1.0f, f2));
                c6Var.setAlpha(pm.V1(0.0f, 1.0f, f2));
                textView.setScaleX(pm.V1(1.0f, 0.9f, f2));
                textView.setScaleY(pm.V1(1.0f, 0.9f, f2));
                textView.setAlpha(pm.V1(1.0f, 0.0f, f2));
                q28Var.s.setAlpha(pm.V1(0.0f, 1.0f, f2));
                break;
            case 19:
                qa8 qa8Var = (qa8) obj;
                AnimatorSet animatorSet4 = qa8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qa8Var.Q = null;
                    if (!z) {
                        qa8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 20:
                wb8 wb8Var = (wb8) obj;
                if (animator.equals(wb8Var.o0)) {
                    if (!z) {
                        wb8Var.d0.setVisibility(4);
                        wb8Var.e0.setVisibility(4);
                    }
                    wb8Var.o0 = null;
                    break;
                }
                break;
            case 21:
                dh8 dh8Var = (dh8) obj;
                ((vl2) dh8Var).H.q1.e();
                if (z) {
                    dh8Var.x.accept(Integer.valueOf(dh8Var.s));
                }
                if (dh8Var.getParent() != null) {
                    ((ViewGroup) dh8Var.getParent()).removeView(dh8Var);
                    break;
                }
                break;
            case 22:
                ((tk8) obj).I = z ? 1.0f : 0.0f;
                break;
            case 23:
                xm8 xm8Var = (xm8) obj;
                xm8Var.U = z ? 1.0f : 0.0f;
                xm8Var.n.invalidate();
                vm8 vm8Var = xm8Var.r;
                if (vm8Var != null) {
                    vm8Var.invalidate();
                    break;
                }
                break;
            case 24:
                st8 st8Var = (st8) obj;
                ProfileActivity profileActivity = st8Var.n;
                if (st8Var.h) {
                    zja zjaVar = profileActivity.X0;
                    if (zjaVar != null) {
                        zjaVar.setClickable(false);
                    }
                } else {
                    st8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                break;
            case 25:
                xy8 xy8Var = (xy8) obj;
                if (z) {
                    xy8Var.c.setVisibility(8);
                    break;
                } else {
                    xy8Var.f.setVisibility(8);
                    break;
                }
            case 26:
                dw9 dw9Var = (dw9) obj;
                if (animator == dw9Var.K) {
                    float f3 = z ? 1.0f : 0.0f;
                    dw9Var.J = f3;
                    dw9Var.setShown(f3);
                    if (!z) {
                        dw9Var.setVisibility(8);
                    }
                    dw9Var.b(true);
                    break;
                }
                break;
            case 27:
                yx9 yx9Var = (yx9) obj;
                yx9Var.w = z ? 1.0f : 0.0f;
                if (yx9Var.W) {
                    yx9Var.R.invalidate();
                    break;
                }
                break;
            case 28:
                z0a z0aVar = (z0a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = z0aVar.w;
                f = z ? 1.0f : 0.0f;
                z0aVar.P = f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(q33.g.getInterpolation(z0aVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = pm.s(z0aVar.P, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setTranslationY((1.0f - s) * pm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setAlpha(s);
                }
                z0aVar.R = null;
                break;
            default:
                xaa xaaVar = (xaa) obj;
                if (xaaVar.n != null && (vd5Var = xaaVar.r) != null) {
                    if (!z) {
                        vd5Var.setVisibility(4);
                    }
                    xaaVar.n = null;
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
                    ((pj6) obj).Z.setVisibility(0);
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
                st8 st8Var = (st8) obj;
                ProfileActivity profileActivity = st8Var.n;
                zja zjaVar = profileActivity.X0;
                if (zjaVar != null && !z) {
                    zjaVar.setClickable(true);
                }
                profileActivity.u4(true);
                st8Var.setVisibility(0);
                profileActivity.F4(false);
                break;
            case 25:
                xy8 xy8Var = (xy8) obj;
                ImageView imageView = xy8Var.c;
                cg2 cg2Var = xy8Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    cg2Var.setAlpha(0.0f);
                    cg2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ ph4(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ph4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
