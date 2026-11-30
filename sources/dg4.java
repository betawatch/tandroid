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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public dg4(View view) {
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
                xh4 xh4Var = (xh4) obj;
                AnimatorSet animatorSet = xh4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    xh4Var.p1 = null;
                    break;
                }
                break;
            case 6:
                ((vd5) obj).h = null;
                break;
            case 8:
                bu5 bu5Var = (bu5) obj;
                AnimatorSet animatorSet2 = bu5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    bu5Var.R1 = null;
                    break;
                }
                break;
            case 20:
                ba8 ba8Var = (ba8) obj;
                AnimatorSet animatorSet3 = ba8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ba8Var.L = null;
                    break;
                }
                break;
            case 21:
                jb8 jb8Var = (jb8) obj;
                if (animator.equals(jb8Var.l0)) {
                    jb8Var.l0 = null;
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
        fi1 fi1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                eg4 eg4Var = (eg4) obj;
                eg4Var.s = z ? 1.0f : 0.0f;
                eg4Var.invalidate();
                break;
            case 1:
                xh4 xh4Var = (xh4) obj;
                AnimatorSet animatorSet = xh4Var.p1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        xh4Var.q1.setVisibility(4);
                    }
                    xh4Var.p1 = null;
                    break;
                }
                break;
            case 2:
                jo4 jo4Var = (jo4) obj;
                jo4Var.n = z ? 1.0f : 0.0f;
                jo4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((tu4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                ha5 ha5Var = (ha5) obj;
                ha5Var.J4 = null;
                ha5Var.H1.getSubtitleTextView().setTranslationY(z ? 0.0f : gl.M(20.0f));
                break;
            case 5:
                pb5 pb5Var = (pb5) obj;
                nb5 nb5Var = pb5Var.a;
                if (!pb5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    pb5Var.d0 = f;
                    pb5Var.W.setPinnedProgress(f);
                    nb5Var.setScaleX(1.0f - (pb5Var.d0 * 0.6f));
                    nb5Var.setScaleY(1.0f - (pb5Var.d0 * 0.6f));
                    if (pb5Var.Y) {
                        pb5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                vd5 vd5Var = (vd5) obj;
                if (vd5Var.h != null && (fi1Var = vd5Var.f) != null) {
                    if (z) {
                        fi1Var.setVisibility(4);
                    } else {
                        vd5Var.n.setVisibility(4);
                    }
                    vd5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                bu5 bu5Var = (bu5) obj;
                AnimatorSet animatorSet2 = bu5Var.R1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        bu5Var.S1.setVisibility(4);
                    }
                    bu5Var.R1 = null;
                    break;
                }
                break;
            case 9:
                lu5 lu5Var = (lu5) obj;
                lu5Var.b2 = z ? 1.0f : 0.0f;
                lu5Var.b.invalidate();
                if (!z) {
                    lu5Var.P1.setVisibility(8);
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
                a78 a78Var = (a78) obj;
                a78Var.c.setAlpha(z ? 0.0f : 1.0f);
                a78Var.a.setAlpha(z ? 0.0f : 0.5f);
                a78Var.invalidate();
                break;
            case 12:
                vi6 vi6Var = (vi6) obj;
                if (!z) {
                    vi6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = vi6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    vi6Var.M = null;
                    break;
                }
                break;
            case 13:
                z67 z67Var = (z67) obj;
                if (z67Var.getParent() != null) {
                    ((ViewGroup) z67Var.getParent()).removeView(z67Var);
                }
                ms1 ms1Var = (ms1) z67Var;
                c67 c67Var = ms1Var.I.x5;
                if (c67Var != null) {
                    c67Var.x = null;
                }
                if (z) {
                    gl.e3(new ls1(ms1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                t67 t67Var = (t67) obj;
                t67Var.Q = null;
                t67Var.g(z, false);
                break;
            case 15:
                fe7 fe7Var = (fe7) obj;
                fe7Var.e = z ? 1.0f : 0.0f;
                fe7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    fe7Var.c[i].setTranslationX(gl.V1(fe7Var.e, 0, -gl.M(62.0f)));
                    fe7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    fe7Var.c[i].setAlpha(gl.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, fe7Var.e));
                    fe7Var.d[i].setTranslationX(gl.V1(fe7Var.e, 0, -gl.M(62.0f)));
                    fe7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    fe7Var.d[i].setAlpha(gl.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, fe7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((wk7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                az7 az7Var = (az7) obj;
                if (!z) {
                    az7Var.J1.setVisibility(8);
                    az7Var.J1.k();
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
                e18 e18Var = (e18) obj;
                TextView textView = e18Var.x;
                b6 b6Var = e18Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(gl.S1(0.8f, 1.0f, f2));
                b6Var.setScaleY(gl.S1(0.8f, 1.0f, f2));
                b6Var.setAlpha(gl.S1(0.0f, 1.0f, f2));
                textView.setScaleX(gl.S1(1.0f, 0.9f, f2));
                textView.setScaleY(gl.S1(1.0f, 0.9f, f2));
                textView.setAlpha(gl.S1(1.0f, 0.0f, f2));
                e18Var.s.setAlpha(gl.S1(0.0f, 1.0f, f2));
                break;
            case 20:
                ba8 ba8Var = (ba8) obj;
                AnimatorSet animatorSet4 = ba8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ba8Var.L = null;
                    if (!z) {
                        ba8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                jb8 jb8Var = (jb8) obj;
                if (animator.equals(jb8Var.l0)) {
                    if (!z) {
                        jb8Var.a0.setVisibility(4);
                        jb8Var.b0.setVisibility(4);
                    }
                    jb8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                qg8 qg8Var = (qg8) obj;
                ((rm2) qg8Var).E.r1.e();
                if (z) {
                    qg8Var.x.accept(Integer.valueOf(qg8Var.s));
                }
                if (qg8Var.getParent() != null) {
                    ((ViewGroup) qg8Var.getParent()).removeView(qg8Var);
                    break;
                }
                break;
            case 23:
                ((lk8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                rm8 rm8Var = (rm8) obj;
                rm8Var.P = z ? 1.0f : 0.0f;
                rm8Var.f.invalidate();
                pm8 pm8Var = rm8Var.h;
                if (pm8Var != null) {
                    pm8Var.invalidate();
                    break;
                }
                break;
            case 25:
                eu8 eu8Var = (eu8) obj;
                ProfileActivity profileActivity = eu8Var.n;
                if (eu8Var.h) {
                    doa doaVar = profileActivity.U0;
                    if (doaVar != null) {
                        doaVar.setClickable(false);
                    }
                } else {
                    eu8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.h4(false);
                break;
            case 26:
                nz8 nz8Var = (nz8) obj;
                if (!z) {
                    nz8Var.f.setVisibility(8);
                    break;
                } else {
                    nz8Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((xf9) obj).x.setVisibility(8);
                    break;
                }
                break;
            case 28:
                zy9 zy9Var = (zy9) obj;
                if (animator == zy9Var.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    zy9Var.G = f3;
                    zy9Var.setShown(f3);
                    if (!z) {
                        zy9Var.setVisibility(8);
                    }
                    zy9Var.b(true);
                    break;
                }
                break;
            default:
                v0a v0aVar = (v0a) obj;
                v0aVar.w = z ? 1.0f : 0.0f;
                if (v0aVar.T) {
                    v0aVar.O.invalidate();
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
                    ((vi6) obj).W.setVisibility(0);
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
                eu8 eu8Var = (eu8) obj;
                ProfileActivity profileActivity = eu8Var.n;
                doa doaVar = profileActivity.U0;
                if (doaVar != null && !z) {
                    doaVar.setClickable(true);
                }
                profileActivity.W3(true);
                eu8Var.setVisibility(0);
                profileActivity.h4(false);
                break;
            case 26:
                nz8 nz8Var = (nz8) obj;
                ImageView imageView = nz8Var.c;
                xg2 xg2Var = nz8Var.f;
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

    public /* synthetic */ dg4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public dg4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
