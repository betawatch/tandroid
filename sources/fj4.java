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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public fj4(View view) {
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
                al4 al4Var = (al4) obj;
                AnimatorSet animatorSet = al4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    al4Var.l1 = null;
                    break;
                }
                break;
            case 6:
                ((gj5) obj).h = null;
                break;
            case 8:
                lz5 lz5Var = (lz5) obj;
                AnimatorSet animatorSet2 = lz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    lz5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                tg8 tg8Var = (tg8) obj;
                AnimatorSet animatorSet3 = tg8Var.N;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    tg8Var.N = null;
                    break;
                }
                break;
            case 21:
                zh8 zh8Var = (zh8) obj;
                if (animator.equals(zh8Var.l0)) {
                    zh8Var.l0 = null;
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
                gj4 gj4Var = (gj4) obj;
                gj4Var.s = z ? 1.0f : 0.0f;
                gj4Var.invalidate();
                break;
            case 1:
                al4 al4Var = (al4) obj;
                AnimatorSet animatorSet = al4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        al4Var.m1.setVisibility(4);
                    }
                    al4Var.l1 = null;
                    break;
                }
                break;
            case 2:
                ir4 ir4Var = (ir4) obj;
                ir4Var.n = z ? 1.0f : 0.0f;
                ir4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((ay4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                uf5 uf5Var = (uf5) obj;
                uf5Var.F4 = null;
                uf5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : bm.M(20.0f));
                break;
            case 5:
                ch5 ch5Var = (ch5) obj;
                ah5 ah5Var = ch5Var.a;
                if (!ch5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    ch5Var.d0 = f;
                    ch5Var.W.setPinnedProgress(f);
                    ah5Var.setScaleX(1.0f - (ch5Var.d0 * 0.6f));
                    ah5Var.setScaleY(1.0f - (ch5Var.d0 * 0.6f));
                    if (ch5Var.Y) {
                        ch5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                gj5 gj5Var = (gj5) obj;
                if (gj5Var.h != null && (oj1Var = gj5Var.f) != null) {
                    if (z) {
                        oj1Var.setVisibility(4);
                    } else {
                        gj5Var.n.setVisibility(4);
                    }
                    gj5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                lz5 lz5Var = (lz5) obj;
                AnimatorSet animatorSet2 = lz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        lz5Var.O1.setVisibility(4);
                    }
                    lz5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                wz5 wz5Var = (wz5) obj;
                wz5Var.X1 = z ? 1.0f : 0.0f;
                wz5Var.b.invalidate();
                if (!z) {
                    wz5Var.L1.setVisibility(8);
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
                sd8 sd8Var = (sd8) obj;
                sd8Var.c.setAlpha(z ? 0.0f : 1.0f);
                sd8Var.a.setAlpha(z ? 0.0f : 0.5f);
                sd8Var.invalidate();
                break;
            case 12:
                ko6 ko6Var = (ko6) obj;
                if (!z) {
                    ko6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = ko6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ko6Var.M = null;
                    break;
                }
                break;
            case 13:
                cc7 cc7Var = (cc7) obj;
                if (cc7Var.getParent() != null) {
                    ((ViewGroup) cc7Var.getParent()).removeView(cc7Var);
                }
                rt1 rt1Var = (rt1) cc7Var;
                eb7 eb7Var = rt1Var.I.x5;
                if (eb7Var != null) {
                    eb7Var.x = null;
                }
                if (z) {
                    bm.g3(new qt1(rt1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                wb7 wb7Var = (wb7) obj;
                wb7Var.Q = null;
                wb7Var.g(z, false);
                break;
            case 15:
                oj7 oj7Var = (oj7) obj;
                oj7Var.e = z ? 1.0f : 0.0f;
                oj7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    oj7Var.c[i].setTranslationX(bm.X1(oj7Var.e, 0, -bm.M(62.0f)));
                    oj7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    oj7Var.c[i].setAlpha(bm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, oj7Var.e));
                    oj7Var.d[i].setTranslationX(bm.X1(oj7Var.e, 0, -bm.M(62.0f)));
                    oj7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    oj7Var.d[i].setAlpha(bm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, oj7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((yp7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                r58 r58Var = (r58) obj;
                if (!z) {
                    r58Var.A1.setVisibility(8);
                    r58Var.A1.k();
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
                t78 t78Var = (t78) obj;
                TextView textView = t78Var.x;
                b6 b6Var = t78Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, f2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, f2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, f2));
                textView.setScaleX(bm.U1(1.0f, 0.9f, f2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, f2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, f2));
                t78Var.s.setAlpha(bm.U1(0.0f, 1.0f, f2));
                break;
            case 20:
                tg8 tg8Var = (tg8) obj;
                AnimatorSet animatorSet4 = tg8Var.N;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    tg8Var.N = null;
                    if (!z) {
                        tg8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                zh8 zh8Var = (zh8) obj;
                if (animator.equals(zh8Var.l0)) {
                    if (!z) {
                        zh8Var.a0.setVisibility(4);
                        zh8Var.b0.setVisibility(4);
                    }
                    zh8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                in8 in8Var = (in8) obj;
                ((uo2) in8Var).E.n1.e();
                if (z) {
                    in8Var.x.accept(Integer.valueOf(in8Var.s));
                }
                if (in8Var.getParent() != null) {
                    ((ViewGroup) in8Var.getParent()).removeView(in8Var);
                    break;
                }
                break;
            case 23:
                ((dr8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                it8 it8Var = (it8) obj;
                it8Var.P = z ? 1.0f : 0.0f;
                it8Var.f.invalidate();
                gt8 gt8Var = it8Var.h;
                if (gt8Var != null) {
                    gt8Var.invalidate();
                    break;
                }
                break;
            case 25:
                b19 b19Var = (b19) obj;
                ProfileActivity profileActivity = b19Var.n;
                if (b19Var.h) {
                    iva ivaVar = profileActivity.U0;
                    if (ivaVar != null) {
                        ivaVar.setClickable(false);
                    }
                } else {
                    b19Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
                break;
            case 26:
                m69 m69Var = (m69) obj;
                if (!z) {
                    m69Var.f.setVisibility(8);
                    break;
                } else {
                    m69Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((hm9) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 28:
                l5a l5aVar = (l5a) obj;
                if (animator == l5aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    l5aVar.G = f3;
                    l5aVar.setShown(f3);
                    if (!z) {
                        l5aVar.setVisibility(8);
                    }
                    l5aVar.b(true);
                    break;
                }
                break;
            default:
                g7a g7aVar = (g7a) obj;
                g7aVar.w = z ? 1.0f : 0.0f;
                if (g7aVar.T) {
                    g7aVar.O.invalidate();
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
                    ((ko6) obj).W.setVisibility(0);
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
                b19 b19Var = (b19) obj;
                ProfileActivity profileActivity = b19Var.n;
                iva ivaVar = profileActivity.U0;
                if (ivaVar != null && !z) {
                    ivaVar.setClickable(true);
                }
                profileActivity.i4(true);
                b19Var.setVisibility(0);
                profileActivity.t4(false);
                break;
            case 26:
                m69 m69Var = (m69) obj;
                ImageView imageView = m69Var.c;
                yi2 yi2Var = m69Var.f;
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

    public /* synthetic */ fj4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public fj4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
