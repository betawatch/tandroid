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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class eh4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public eh4(View view) {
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
                bj4 bj4Var = (bj4) obj;
                AnimatorSet animatorSet = bj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bj4Var.l1 = null;
                    break;
                }
                break;
            case 6:
                ((xf5) obj).h = null;
                break;
            case 8:
                cw5 cw5Var = (cw5) obj;
                AnimatorSet animatorSet2 = cw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    cw5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                nc8 nc8Var = (nc8) obj;
                AnimatorSet animatorSet3 = nc8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    nc8Var.L = null;
                    break;
                }
                break;
            case 21:
                ud8 ud8Var = (ud8) obj;
                if (animator.equals(ud8Var.l0)) {
                    ud8Var.l0 = null;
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
        ri1 ri1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                fh4 fh4Var = (fh4) obj;
                fh4Var.s = z ? 1.0f : 0.0f;
                fh4Var.invalidate();
                break;
            case 1:
                bj4 bj4Var = (bj4) obj;
                AnimatorSet animatorSet = bj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        bj4Var.m1.setVisibility(4);
                    }
                    bj4Var.l1 = null;
                    break;
                }
                break;
            case 2:
                kp4 kp4Var = (kp4) obj;
                kp4Var.n = z ? 1.0f : 0.0f;
                kp4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((yv4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                jc5 jc5Var = (jc5) obj;
                jc5Var.F4 = null;
                jc5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : gl.M(20.0f));
                break;
            case 5:
                rd5 rd5Var = (rd5) obj;
                pd5 pd5Var = rd5Var.a;
                if (!rd5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    rd5Var.d0 = f;
                    rd5Var.W.setPinnedProgress(f);
                    pd5Var.setScaleX(1.0f - (rd5Var.d0 * 0.6f));
                    pd5Var.setScaleY(1.0f - (rd5Var.d0 * 0.6f));
                    if (rd5Var.Y) {
                        rd5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                xf5 xf5Var = (xf5) obj;
                if (xf5Var.h != null && (ri1Var = xf5Var.f) != null) {
                    if (z) {
                        ri1Var.setVisibility(4);
                    } else {
                        xf5Var.n.setVisibility(4);
                    }
                    xf5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                cw5 cw5Var = (cw5) obj;
                AnimatorSet animatorSet2 = cw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        cw5Var.O1.setVisibility(4);
                    }
                    cw5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                mw5 mw5Var = (mw5) obj;
                mw5Var.X1 = z ? 1.0f : 0.0f;
                mw5Var.b.invalidate();
                if (!z) {
                    mw5Var.L1.setVisibility(8);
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
                    gl.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 11:
                l98 l98Var = (l98) obj;
                l98Var.c.setAlpha(z ? 0.0f : 1.0f);
                l98Var.a.setAlpha(z ? 0.0f : 0.5f);
                l98Var.invalidate();
                break;
            case 12:
                xk6 xk6Var = (xk6) obj;
                if (!z) {
                    xk6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = xk6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    xk6Var.M = null;
                    break;
                }
                break;
            case 13:
                b97 b97Var = (b97) obj;
                if (b97Var.getParent() != null) {
                    ((ViewGroup) b97Var.getParent()).removeView(b97Var);
                }
                ys1 ys1Var = (ys1) b97Var;
                d87 d87Var = ys1Var.I.x5;
                if (d87Var != null) {
                    d87Var.x = null;
                }
                if (z) {
                    gl.e3(new xs1(ys1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                v87 v87Var = (v87) obj;
                v87Var.Q = null;
                v87Var.g(z, false);
                break;
            case 15:
                ig7 ig7Var = (ig7) obj;
                ig7Var.e = z ? 1.0f : 0.0f;
                ig7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    ig7Var.c[i].setTranslationX(gl.V1(ig7Var.e, 0, -gl.M(62.0f)));
                    ig7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    ig7Var.c[i].setAlpha(gl.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, ig7Var.e));
                    ig7Var.d[i].setTranslationX(gl.V1(ig7Var.e, 0, -gl.M(62.0f)));
                    ig7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    ig7Var.d[i].setAlpha(gl.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, ig7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((ym7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                m18 m18Var = (m18) obj;
                if (!z) {
                    m18Var.P1.setVisibility(8);
                    m18Var.P1.k();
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
                o38 o38Var = (o38) obj;
                TextView textView = o38Var.x;
                b6 b6Var = o38Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(gl.S1(0.8f, 1.0f, f2));
                b6Var.setScaleY(gl.S1(0.8f, 1.0f, f2));
                b6Var.setAlpha(gl.S1(0.0f, 1.0f, f2));
                textView.setScaleX(gl.S1(1.0f, 0.9f, f2));
                textView.setScaleY(gl.S1(1.0f, 0.9f, f2));
                textView.setAlpha(gl.S1(1.0f, 0.0f, f2));
                o38Var.s.setAlpha(gl.S1(0.0f, 1.0f, f2));
                break;
            case 20:
                nc8 nc8Var = (nc8) obj;
                AnimatorSet animatorSet4 = nc8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    nc8Var.L = null;
                    if (!z) {
                        nc8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                ud8 ud8Var = (ud8) obj;
                if (animator.equals(ud8Var.l0)) {
                    if (!z) {
                        ud8Var.a0.setVisibility(4);
                        ud8Var.b0.setVisibility(4);
                    }
                    ud8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                ej8 ej8Var = (ej8) obj;
                ((ln2) ej8Var).E.n1.e();
                if (z) {
                    ej8Var.x.accept(Integer.valueOf(ej8Var.s));
                }
                if (ej8Var.getParent() != null) {
                    ((ViewGroup) ej8Var.getParent()).removeView(ej8Var);
                    break;
                }
                break;
            case 23:
                ((an8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                fp8 fp8Var = (fp8) obj;
                fp8Var.P = z ? 1.0f : 0.0f;
                fp8Var.f.invalidate();
                dp8 dp8Var = fp8Var.h;
                if (dp8Var != null) {
                    dp8Var.invalidate();
                    break;
                }
                break;
            case 25:
                rw8 rw8Var = (rw8) obj;
                ProfileActivity profileActivity = rw8Var.n;
                if (rw8Var.h) {
                    sqa sqaVar = profileActivity.U0;
                    if (sqaVar != null) {
                        sqaVar.setClickable(false);
                    }
                } else {
                    rw8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.i4(false);
                break;
            case 26:
                a29 a29Var = (a29) obj;
                if (!z) {
                    a29Var.f.setVisibility(8);
                    break;
                } else {
                    a29Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((ii9) obj).x.setVisibility(8);
                    break;
                }
                break;
            case 28:
                k1a k1aVar = (k1a) obj;
                if (animator == k1aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    k1aVar.G = f3;
                    k1aVar.setShown(f3);
                    if (!z) {
                        k1aVar.setVisibility(8);
                    }
                    k1aVar.b(true);
                    break;
                }
                break;
            default:
                f3a f3aVar = (f3a) obj;
                f3aVar.w = z ? 1.0f : 0.0f;
                if (f3aVar.T) {
                    f3aVar.O.invalidate();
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
                    ((xk6) obj).W.setVisibility(0);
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
                rw8 rw8Var = (rw8) obj;
                ProfileActivity profileActivity = rw8Var.n;
                sqa sqaVar = profileActivity.U0;
                if (sqaVar != null && !z) {
                    sqaVar.setClickable(true);
                }
                profileActivity.X3(true);
                rw8Var.setVisibility(0);
                profileActivity.i4(false);
                break;
            case 26:
                a29 a29Var = (a29) obj;
                ImageView imageView = a29Var.c;
                qh2 qh2Var = a29Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    qh2Var.setAlpha(0.0f);
                    qh2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ eh4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public eh4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
