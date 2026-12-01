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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fh4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public fh4(View view) {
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
                cj4 cj4Var = (cj4) obj;
                AnimatorSet animatorSet = cj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    cj4Var.l1 = null;
                    break;
                }
                break;
            case 6:
                ((yf5) obj).h = null;
                break;
            case 8:
                dw5 dw5Var = (dw5) obj;
                AnimatorSet animatorSet2 = dw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    dw5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                mc8 mc8Var = (mc8) obj;
                AnimatorSet animatorSet3 = mc8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    mc8Var.L = null;
                    break;
                }
                break;
            case 21:
                td8 td8Var = (td8) obj;
                if (animator.equals(td8Var.l0)) {
                    td8Var.l0 = null;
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
                gh4 gh4Var = (gh4) obj;
                gh4Var.s = z ? 1.0f : 0.0f;
                gh4Var.invalidate();
                break;
            case 1:
                cj4 cj4Var = (cj4) obj;
                AnimatorSet animatorSet = cj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        cj4Var.m1.setVisibility(4);
                    }
                    cj4Var.l1 = null;
                    break;
                }
                break;
            case 2:
                lp4 lp4Var = (lp4) obj;
                lp4Var.n = z ? 1.0f : 0.0f;
                lp4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((zv4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                jc5 jc5Var = (jc5) obj;
                jc5Var.F4 = null;
                jc5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : gl.M(20.0f));
                break;
            case 5:
                sd5 sd5Var = (sd5) obj;
                qd5 qd5Var = sd5Var.a;
                if (!sd5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    sd5Var.d0 = f;
                    sd5Var.W.setPinnedProgress(f);
                    qd5Var.setScaleX(1.0f - (sd5Var.d0 * 0.6f));
                    qd5Var.setScaleY(1.0f - (sd5Var.d0 * 0.6f));
                    if (sd5Var.Y) {
                        sd5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                yf5 yf5Var = (yf5) obj;
                if (yf5Var.h != null && (ri1Var = yf5Var.f) != null) {
                    if (z) {
                        ri1Var.setVisibility(4);
                    } else {
                        yf5Var.n.setVisibility(4);
                    }
                    yf5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                dw5 dw5Var = (dw5) obj;
                AnimatorSet animatorSet2 = dw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        dw5Var.O1.setVisibility(4);
                    }
                    dw5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                nw5 nw5Var = (nw5) obj;
                nw5Var.X1 = z ? 1.0f : 0.0f;
                nw5Var.b.invalidate();
                if (!z) {
                    nw5Var.L1.setVisibility(8);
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
                k98 k98Var = (k98) obj;
                k98Var.c.setAlpha(z ? 0.0f : 1.0f);
                k98Var.a.setAlpha(z ? 0.0f : 0.5f);
                k98Var.invalidate();
                break;
            case 12:
                yk6 yk6Var = (yk6) obj;
                if (!z) {
                    yk6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = yk6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yk6Var.M = null;
                    break;
                }
                break;
            case 13:
                c97 c97Var = (c97) obj;
                if (c97Var.getParent() != null) {
                    ((ViewGroup) c97Var.getParent()).removeView(c97Var);
                }
                ys1 ys1Var = (ys1) c97Var;
                e87 e87Var = ys1Var.I.x5;
                if (e87Var != null) {
                    e87Var.x = null;
                }
                if (z) {
                    gl.e3(new xs1(ys1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                w87 w87Var = (w87) obj;
                w87Var.Q = null;
                w87Var.g(z, false);
                break;
            case 15:
                jg7 jg7Var = (jg7) obj;
                jg7Var.e = z ? 1.0f : 0.0f;
                jg7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    jg7Var.c[i].setTranslationX(gl.V1(jg7Var.e, 0, -gl.M(62.0f)));
                    jg7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    jg7Var.c[i].setAlpha(gl.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, jg7Var.e));
                    jg7Var.d[i].setTranslationX(gl.V1(jg7Var.e, 0, -gl.M(62.0f)));
                    jg7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    jg7Var.d[i].setAlpha(gl.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, jg7Var.e));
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
                l18 l18Var = (l18) obj;
                if (!z) {
                    l18Var.P1.setVisibility(8);
                    l18Var.P1.k();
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
                mc8 mc8Var = (mc8) obj;
                AnimatorSet animatorSet4 = mc8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    mc8Var.L = null;
                    if (!z) {
                        mc8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                td8 td8Var = (td8) obj;
                if (animator.equals(td8Var.l0)) {
                    if (!z) {
                        td8Var.a0.setVisibility(4);
                        td8Var.b0.setVisibility(4);
                    }
                    td8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                cj8 cj8Var = (cj8) obj;
                ((ln2) cj8Var).E.n1.e();
                if (z) {
                    cj8Var.x.accept(Integer.valueOf(cj8Var.s));
                }
                if (cj8Var.getParent() != null) {
                    ((ViewGroup) cj8Var.getParent()).removeView(cj8Var);
                    break;
                }
                break;
            case 23:
                ((zm8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                ep8 ep8Var = (ep8) obj;
                ep8Var.P = z ? 1.0f : 0.0f;
                ep8Var.f.invalidate();
                cp8 cp8Var = ep8Var.h;
                if (cp8Var != null) {
                    cp8Var.invalidate();
                    break;
                }
                break;
            case 25:
                qw8 qw8Var = (qw8) obj;
                ProfileActivity profileActivity = qw8Var.n;
                if (qw8Var.h) {
                    rqa rqaVar = profileActivity.U0;
                    if (rqaVar != null) {
                        rqaVar.setClickable(false);
                    }
                } else {
                    qw8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.h4(false);
                break;
            case 26:
                z19 z19Var = (z19) obj;
                if (!z) {
                    z19Var.f.setVisibility(8);
                    break;
                } else {
                    z19Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((ii9) obj).x.setVisibility(8);
                    break;
                }
                break;
            case 28:
                j1a j1aVar = (j1a) obj;
                if (animator == j1aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    j1aVar.G = f3;
                    j1aVar.setShown(f3);
                    if (!z) {
                        j1aVar.setVisibility(8);
                    }
                    j1aVar.b(true);
                    break;
                }
                break;
            default:
                e3a e3aVar = (e3a) obj;
                e3aVar.w = z ? 1.0f : 0.0f;
                if (e3aVar.T) {
                    e3aVar.O.invalidate();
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
                    ((yk6) obj).W.setVisibility(0);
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
                qw8 qw8Var = (qw8) obj;
                ProfileActivity profileActivity = qw8Var.n;
                rqa rqaVar = profileActivity.U0;
                if (rqaVar != null && !z) {
                    rqaVar.setClickable(true);
                }
                profileActivity.W3(true);
                qw8Var.setVisibility(0);
                profileActivity.h4(false);
                break;
            case 26:
                z19 z19Var = (z19) obj;
                ImageView imageView = z19Var.c;
                qh2 qh2Var = z19Var.f;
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

    public /* synthetic */ fh4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public fh4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
