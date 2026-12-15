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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public gj4(View view) {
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
                bl4 bl4Var = (bl4) obj;
                AnimatorSet animatorSet = bl4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bl4Var.l1 = null;
                    break;
                }
                break;
            case 6:
                ((jj5) obj).h = null;
                break;
            case 8:
                oz5 oz5Var = (oz5) obj;
                AnimatorSet animatorSet2 = oz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    oz5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                wg8 wg8Var = (wg8) obj;
                AnimatorSet animatorSet3 = wg8Var.N;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    wg8Var.N = null;
                    break;
                }
                break;
            case 21:
                ci8 ci8Var = (ci8) obj;
                if (animator.equals(ci8Var.l0)) {
                    ci8Var.l0 = null;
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
                hj4 hj4Var = (hj4) obj;
                hj4Var.s = z ? 1.0f : 0.0f;
                hj4Var.invalidate();
                break;
            case 1:
                bl4 bl4Var = (bl4) obj;
                AnimatorSet animatorSet = bl4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        bl4Var.m1.setVisibility(4);
                    }
                    bl4Var.l1 = null;
                    break;
                }
                break;
            case 2:
                jr4 jr4Var = (jr4) obj;
                jr4Var.n = z ? 1.0f : 0.0f;
                jr4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((dy4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                xf5 xf5Var = (xf5) obj;
                xf5Var.F4 = null;
                xf5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : bm.M(20.0f));
                break;
            case 5:
                fh5 fh5Var = (fh5) obj;
                dh5 dh5Var = fh5Var.a;
                if (!fh5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    fh5Var.d0 = f;
                    fh5Var.W.setPinnedProgress(f);
                    dh5Var.setScaleX(1.0f - (fh5Var.d0 * 0.6f));
                    dh5Var.setScaleY(1.0f - (fh5Var.d0 * 0.6f));
                    if (fh5Var.Y) {
                        fh5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                jj5 jj5Var = (jj5) obj;
                if (jj5Var.h != null && (oj1Var = jj5Var.f) != null) {
                    if (z) {
                        oj1Var.setVisibility(4);
                    } else {
                        jj5Var.n.setVisibility(4);
                    }
                    jj5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                oz5 oz5Var = (oz5) obj;
                AnimatorSet animatorSet2 = oz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        oz5Var.O1.setVisibility(4);
                    }
                    oz5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                zz5 zz5Var = (zz5) obj;
                zz5Var.X1 = z ? 1.0f : 0.0f;
                zz5Var.b.invalidate();
                if (!z) {
                    zz5Var.L1.setVisibility(8);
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
                vd8 vd8Var = (vd8) obj;
                vd8Var.c.setAlpha(z ? 0.0f : 1.0f);
                vd8Var.a.setAlpha(z ? 0.0f : 0.5f);
                vd8Var.invalidate();
                break;
            case 12:
                no6 no6Var = (no6) obj;
                if (!z) {
                    no6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = no6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    no6Var.M = null;
                    break;
                }
                break;
            case 13:
                fc7 fc7Var = (fc7) obj;
                if (fc7Var.getParent() != null) {
                    ((ViewGroup) fc7Var.getParent()).removeView(fc7Var);
                }
                rt1 rt1Var = (rt1) fc7Var;
                hb7 hb7Var = rt1Var.I.x5;
                if (hb7Var != null) {
                    hb7Var.x = null;
                }
                if (z) {
                    bm.g3(new qt1(rt1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                zb7 zb7Var = (zb7) obj;
                zb7Var.Q = null;
                zb7Var.g(z, false);
                break;
            case 15:
                rj7 rj7Var = (rj7) obj;
                rj7Var.e = z ? 1.0f : 0.0f;
                rj7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    rj7Var.c[i].setTranslationX(bm.X1(rj7Var.e, 0, -bm.M(62.0f)));
                    rj7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    rj7Var.c[i].setAlpha(bm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, rj7Var.e));
                    rj7Var.d[i].setTranslationX(bm.X1(rj7Var.e, 0, -bm.M(62.0f)));
                    rj7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    rj7Var.d[i].setAlpha(bm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, rj7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((bq7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                u58 u58Var = (u58) obj;
                if (!z) {
                    u58Var.A1.setVisibility(8);
                    u58Var.A1.k();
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
                w78 w78Var = (w78) obj;
                TextView textView = w78Var.x;
                b6 b6Var = w78Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, f2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, f2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, f2));
                textView.setScaleX(bm.U1(1.0f, 0.9f, f2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, f2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, f2));
                w78Var.s.setAlpha(bm.U1(0.0f, 1.0f, f2));
                break;
            case 20:
                wg8 wg8Var = (wg8) obj;
                AnimatorSet animatorSet4 = wg8Var.N;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    wg8Var.N = null;
                    if (!z) {
                        wg8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                ci8 ci8Var = (ci8) obj;
                if (animator.equals(ci8Var.l0)) {
                    if (!z) {
                        ci8Var.a0.setVisibility(4);
                        ci8Var.b0.setVisibility(4);
                    }
                    ci8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                ln8 ln8Var = (ln8) obj;
                ((uo2) ln8Var).E.n1.e();
                if (z) {
                    ln8Var.x.accept(Integer.valueOf(ln8Var.s));
                }
                if (ln8Var.getParent() != null) {
                    ((ViewGroup) ln8Var.getParent()).removeView(ln8Var);
                    break;
                }
                break;
            case 23:
                ((gr8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                lt8 lt8Var = (lt8) obj;
                lt8Var.P = z ? 1.0f : 0.0f;
                lt8Var.f.invalidate();
                jt8 jt8Var = lt8Var.h;
                if (jt8Var != null) {
                    jt8Var.invalidate();
                    break;
                }
                break;
            case 25:
                e19 e19Var = (e19) obj;
                ProfileActivity profileActivity = e19Var.n;
                if (e19Var.h) {
                    lva lvaVar = profileActivity.U0;
                    if (lvaVar != null) {
                        lvaVar.setClickable(false);
                    }
                } else {
                    e19Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
                break;
            case 26:
                p69 p69Var = (p69) obj;
                if (!z) {
                    p69Var.f.setVisibility(8);
                    break;
                } else {
                    p69Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((km9) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 28:
                o5a o5aVar = (o5a) obj;
                if (animator == o5aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    o5aVar.G = f3;
                    o5aVar.setShown(f3);
                    if (!z) {
                        o5aVar.setVisibility(8);
                    }
                    o5aVar.b(true);
                    break;
                }
                break;
            default:
                j7a j7aVar = (j7a) obj;
                j7aVar.w = z ? 1.0f : 0.0f;
                if (j7aVar.T) {
                    j7aVar.O.invalidate();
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
                    ((no6) obj).W.setVisibility(0);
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
                e19 e19Var = (e19) obj;
                ProfileActivity profileActivity = e19Var.n;
                lva lvaVar = profileActivity.U0;
                if (lvaVar != null && !z) {
                    lvaVar.setClickable(true);
                }
                profileActivity.i4(true);
                e19Var.setVisibility(0);
                profileActivity.t4(false);
                break;
            case 26:
                p69 p69Var = (p69) obj;
                ImageView imageView = p69Var.c;
                yi2 yi2Var = p69Var.f;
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

    public /* synthetic */ gj4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public gj4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
