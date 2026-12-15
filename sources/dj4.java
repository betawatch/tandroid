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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public dj4(View view) {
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
                yk4 yk4Var = (yk4) obj;
                AnimatorSet animatorSet = yk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yk4Var.l1 = null;
                    break;
                }
                break;
            case 6:
                ((ej5) obj).h = null;
                break;
            case 8:
                jz5 jz5Var = (jz5) obj;
                AnimatorSet animatorSet2 = jz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jz5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                qg8 qg8Var = (qg8) obj;
                AnimatorSet animatorSet3 = qg8Var.N;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qg8Var.N = null;
                    break;
                }
                break;
            case 21:
                wh8 wh8Var = (wh8) obj;
                if (animator.equals(wh8Var.l0)) {
                    wh8Var.l0 = null;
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
        oj1 oj1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ej4 ej4Var = (ej4) obj;
                ej4Var.s = z ? 1.0f : 0.0f;
                ej4Var.invalidate();
                break;
            case 1:
                yk4 yk4Var = (yk4) obj;
                AnimatorSet animatorSet = yk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        yk4Var.m1.setVisibility(4);
                    }
                    yk4Var.l1 = null;
                    break;
                }
                break;
            case 2:
                gr4 gr4Var = (gr4) obj;
                gr4Var.n = z ? 1.0f : 0.0f;
                gr4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((yx4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                sf5 sf5Var = (sf5) obj;
                sf5Var.F4 = null;
                sf5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : bm.M(20.0f));
                break;
            case 5:
                ah5 ah5Var = (ah5) obj;
                yg5 yg5Var = ah5Var.a;
                if (!ah5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    ah5Var.d0 = f;
                    ah5Var.W.setPinnedProgress(f);
                    yg5Var.setScaleX(1.0f - (ah5Var.d0 * 0.6f));
                    yg5Var.setScaleY(1.0f - (ah5Var.d0 * 0.6f));
                    if (ah5Var.Y) {
                        ah5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                ej5 ej5Var = (ej5) obj;
                if (ej5Var.h != null && (oj1Var = ej5Var.f) != null) {
                    if (z) {
                        oj1Var.setVisibility(4);
                    } else {
                        ej5Var.n.setVisibility(4);
                    }
                    ej5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                jz5 jz5Var = (jz5) obj;
                AnimatorSet animatorSet2 = jz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jz5Var.O1.setVisibility(4);
                    }
                    jz5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                uz5 uz5Var = (uz5) obj;
                uz5Var.X1 = z ? 1.0f : 0.0f;
                uz5Var.b.invalidate();
                if (!z) {
                    uz5Var.L1.setVisibility(8);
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
                    bm.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 11:
                pd8 pd8Var = (pd8) obj;
                pd8Var.c.setAlpha(z ? 0.0f : 1.0f);
                pd8Var.a.setAlpha(z ? 0.0f : 0.5f);
                pd8Var.invalidate();
                break;
            case 12:
                io6 io6Var = (io6) obj;
                if (!z) {
                    io6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = io6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    io6Var.M = null;
                    break;
                }
                break;
            case 13:
                yb7 yb7Var = (yb7) obj;
                if (yb7Var.getParent() != null) {
                    ((ViewGroup) yb7Var.getParent()).removeView(yb7Var);
                }
                rt1 rt1Var = (rt1) yb7Var;
                bb7 bb7Var = rt1Var.I.x5;
                if (bb7Var != null) {
                    bb7Var.x = null;
                }
                if (z) {
                    bm.g3(new qt1(rt1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                sb7 sb7Var = (sb7) obj;
                sb7Var.Q = null;
                sb7Var.g(z, false);
                break;
            case 15:
                lj7 lj7Var = (lj7) obj;
                lj7Var.e = z ? 1.0f : 0.0f;
                lj7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    lj7Var.c[i].setTranslationX(bm.X1(lj7Var.e, 0, -bm.M(62.0f)));
                    lj7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    lj7Var.c[i].setAlpha(bm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, lj7Var.e));
                    lj7Var.d[i].setTranslationX(bm.X1(lj7Var.e, 0, -bm.M(62.0f)));
                    lj7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    lj7Var.d[i].setAlpha(bm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, lj7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((vp7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                o58 o58Var = (o58) obj;
                if (!z) {
                    o58Var.A1.setVisibility(8);
                    o58Var.A1.k();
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
                q78 q78Var = (q78) obj;
                TextView textView = q78Var.x;
                b6 b6Var = q78Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, f2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, f2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, f2));
                textView.setScaleX(bm.U1(1.0f, 0.9f, f2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, f2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, f2));
                q78Var.s.setAlpha(bm.U1(0.0f, 1.0f, f2));
                break;
            case 20:
                qg8 qg8Var = (qg8) obj;
                AnimatorSet animatorSet4 = qg8Var.N;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qg8Var.N = null;
                    if (!z) {
                        qg8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                wh8 wh8Var = (wh8) obj;
                if (animator.equals(wh8Var.l0)) {
                    if (!z) {
                        wh8Var.a0.setVisibility(4);
                        wh8Var.b0.setVisibility(4);
                    }
                    wh8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                fn8 fn8Var = (fn8) obj;
                ((uo2) fn8Var).E.n1.e();
                if (z) {
                    fn8Var.x.accept(Integer.valueOf(fn8Var.s));
                }
                if (fn8Var.getParent() != null) {
                    ((ViewGroup) fn8Var.getParent()).removeView(fn8Var);
                    break;
                }
                break;
            case 23:
                ((ar8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                ft8 ft8Var = (ft8) obj;
                ft8Var.P = z ? 1.0f : 0.0f;
                ft8Var.f.invalidate();
                dt8 dt8Var = ft8Var.h;
                if (dt8Var != null) {
                    dt8Var.invalidate();
                    break;
                }
                break;
            case 25:
                y09 y09Var = (y09) obj;
                ProfileActivity profileActivity = y09Var.n;
                if (y09Var.h) {
                    fva fvaVar = profileActivity.U0;
                    if (fvaVar != null) {
                        fvaVar.setClickable(false);
                    }
                } else {
                    y09Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
                break;
            case 26:
                j69 j69Var = (j69) obj;
                if (!z) {
                    j69Var.f.setVisibility(8);
                    break;
                } else {
                    j69Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((em9) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 28:
                i5a i5aVar = (i5a) obj;
                if (animator == i5aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    i5aVar.G = f3;
                    i5aVar.setShown(f3);
                    if (!z) {
                        i5aVar.setVisibility(8);
                    }
                    i5aVar.b(true);
                    break;
                }
                break;
            default:
                d7a d7aVar = (d7a) obj;
                d7aVar.w = z ? 1.0f : 0.0f;
                if (d7aVar.T) {
                    d7aVar.O.invalidate();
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
                    ((io6) obj).W.setVisibility(0);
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
                y09 y09Var = (y09) obj;
                ProfileActivity profileActivity = y09Var.n;
                fva fvaVar = profileActivity.U0;
                if (fvaVar != null && !z) {
                    fvaVar.setClickable(true);
                }
                profileActivity.i4(true);
                y09Var.setVisibility(0);
                profileActivity.t4(false);
                break;
            case 26:
                j69 j69Var = (j69) obj;
                ImageView imageView = j69Var.c;
                yi2 yi2Var = j69Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    yi2Var.setAlpha(0.0f);
                    yi2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ dj4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public dj4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
