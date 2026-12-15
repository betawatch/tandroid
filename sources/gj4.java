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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                ((hj5) obj).h = null;
                break;
            case 8:
                mz5 mz5Var = (mz5) obj;
                AnimatorSet animatorSet2 = mz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    mz5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                ug8 ug8Var = (ug8) obj;
                AnimatorSet animatorSet3 = ug8Var.N;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ug8Var.N = null;
                    break;
                }
                break;
            case 21:
                ai8 ai8Var = (ai8) obj;
                if (animator.equals(ai8Var.l0)) {
                    ai8Var.l0 = null;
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
                    ((by4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                vf5 vf5Var = (vf5) obj;
                vf5Var.F4 = null;
                vf5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : bm.M(20.0f));
                break;
            case 5:
                dh5 dh5Var = (dh5) obj;
                bh5 bh5Var = dh5Var.a;
                if (!dh5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    dh5Var.d0 = f;
                    dh5Var.W.setPinnedProgress(f);
                    bh5Var.setScaleX(1.0f - (dh5Var.d0 * 0.6f));
                    bh5Var.setScaleY(1.0f - (dh5Var.d0 * 0.6f));
                    if (dh5Var.Y) {
                        dh5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                hj5 hj5Var = (hj5) obj;
                if (hj5Var.h != null && (oj1Var = hj5Var.f) != null) {
                    if (z) {
                        oj1Var.setVisibility(4);
                    } else {
                        hj5Var.n.setVisibility(4);
                    }
                    hj5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                mz5 mz5Var = (mz5) obj;
                AnimatorSet animatorSet2 = mz5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        mz5Var.O1.setVisibility(4);
                    }
                    mz5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                xz5 xz5Var = (xz5) obj;
                xz5Var.X1 = z ? 1.0f : 0.0f;
                xz5Var.b.invalidate();
                if (!z) {
                    xz5Var.L1.setVisibility(8);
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
                td8 td8Var = (td8) obj;
                td8Var.c.setAlpha(z ? 0.0f : 1.0f);
                td8Var.a.setAlpha(z ? 0.0f : 0.5f);
                td8Var.invalidate();
                break;
            case 12:
                lo6 lo6Var = (lo6) obj;
                if (!z) {
                    lo6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = lo6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    lo6Var.M = null;
                    break;
                }
                break;
            case 13:
                dc7 dc7Var = (dc7) obj;
                if (dc7Var.getParent() != null) {
                    ((ViewGroup) dc7Var.getParent()).removeView(dc7Var);
                }
                rt1 rt1Var = (rt1) dc7Var;
                fb7 fb7Var = rt1Var.I.x5;
                if (fb7Var != null) {
                    fb7Var.x = null;
                }
                if (z) {
                    bm.g3(new qt1(rt1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                xb7 xb7Var = (xb7) obj;
                xb7Var.Q = null;
                xb7Var.g(z, false);
                break;
            case 15:
                pj7 pj7Var = (pj7) obj;
                pj7Var.e = z ? 1.0f : 0.0f;
                pj7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    pj7Var.c[i].setTranslationX(bm.X1(pj7Var.e, 0, -bm.M(62.0f)));
                    pj7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    pj7Var.c[i].setAlpha(bm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, pj7Var.e));
                    pj7Var.d[i].setTranslationX(bm.X1(pj7Var.e, 0, -bm.M(62.0f)));
                    pj7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    pj7Var.d[i].setAlpha(bm.U1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, pj7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((zp7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                s58 s58Var = (s58) obj;
                if (!z) {
                    s58Var.A1.setVisibility(8);
                    s58Var.A1.k();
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
                u78 u78Var = (u78) obj;
                TextView textView = u78Var.x;
                b6 b6Var = u78Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, f2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, f2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, f2));
                textView.setScaleX(bm.U1(1.0f, 0.9f, f2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, f2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, f2));
                u78Var.s.setAlpha(bm.U1(0.0f, 1.0f, f2));
                break;
            case 20:
                ug8 ug8Var = (ug8) obj;
                AnimatorSet animatorSet4 = ug8Var.N;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ug8Var.N = null;
                    if (!z) {
                        ug8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                ai8 ai8Var = (ai8) obj;
                if (animator.equals(ai8Var.l0)) {
                    if (!z) {
                        ai8Var.a0.setVisibility(4);
                        ai8Var.b0.setVisibility(4);
                    }
                    ai8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                jn8 jn8Var = (jn8) obj;
                ((uo2) jn8Var).E.n1.e();
                if (z) {
                    jn8Var.x.accept(Integer.valueOf(jn8Var.s));
                }
                if (jn8Var.getParent() != null) {
                    ((ViewGroup) jn8Var.getParent()).removeView(jn8Var);
                    break;
                }
                break;
            case 23:
                ((er8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                jt8 jt8Var = (jt8) obj;
                jt8Var.P = z ? 1.0f : 0.0f;
                jt8Var.f.invalidate();
                ht8 ht8Var = jt8Var.h;
                if (ht8Var != null) {
                    ht8Var.invalidate();
                    break;
                }
                break;
            case 25:
                c19 c19Var = (c19) obj;
                ProfileActivity profileActivity = c19Var.n;
                if (c19Var.h) {
                    jva jvaVar = profileActivity.U0;
                    if (jvaVar != null) {
                        jvaVar.setClickable(false);
                    }
                } else {
                    c19Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
                break;
            case 26:
                n69 n69Var = (n69) obj;
                if (!z) {
                    n69Var.f.setVisibility(8);
                    break;
                } else {
                    n69Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((im9) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 28:
                m5a m5aVar = (m5a) obj;
                if (animator == m5aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    m5aVar.G = f3;
                    m5aVar.setShown(f3);
                    if (!z) {
                        m5aVar.setVisibility(8);
                    }
                    m5aVar.b(true);
                    break;
                }
                break;
            default:
                h7a h7aVar = (h7a) obj;
                h7aVar.w = z ? 1.0f : 0.0f;
                if (h7aVar.T) {
                    h7aVar.O.invalidate();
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
                    ((lo6) obj).W.setVisibility(0);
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
                c19 c19Var = (c19) obj;
                ProfileActivity profileActivity = c19Var.n;
                jva jvaVar = profileActivity.U0;
                if (jvaVar != null && !z) {
                    jvaVar.setClickable(true);
                }
                profileActivity.i4(true);
                c19Var.setVisibility(0);
                profileActivity.t4(false);
                break;
            case 26:
                n69 n69Var = (n69) obj;
                ImageView imageView = n69Var.c;
                yi2 yi2Var = n69Var.f;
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
