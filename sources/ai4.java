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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ai4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public ai4(View view) {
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
                wj4 wj4Var = (wj4) obj;
                AnimatorSet animatorSet = wj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wj4Var.l1 = null;
                    break;
                }
                break;
            case 6:
                ((sg5) obj).h = null;
                break;
            case 8:
                xw5 xw5Var = (xw5) obj;
                AnimatorSet animatorSet2 = xw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    xw5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                dd8 dd8Var = (dd8) obj;
                AnimatorSet animatorSet3 = dd8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    dd8Var.L = null;
                    break;
                }
                break;
            case 21:
                ke8 ke8Var = (ke8) obj;
                if (animator.equals(ke8Var.l0)) {
                    ke8Var.l0 = null;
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
        ej1 ej1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                bi4 bi4Var = (bi4) obj;
                bi4Var.s = z ? 1.0f : 0.0f;
                bi4Var.invalidate();
                break;
            case 1:
                wj4 wj4Var = (wj4) obj;
                AnimatorSet animatorSet = wj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        wj4Var.m1.setVisibility(4);
                    }
                    wj4Var.l1 = null;
                    break;
                }
                break;
            case 2:
                eq4 eq4Var = (eq4) obj;
                eq4Var.n = z ? 1.0f : 0.0f;
                eq4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((sw4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                ed5 ed5Var = (ed5) obj;
                ed5Var.F4 = null;
                ed5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : ol.M(20.0f));
                break;
            case 5:
                me5 me5Var = (me5) obj;
                ke5 ke5Var = me5Var.a;
                if (!me5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    me5Var.d0 = f;
                    me5Var.W.setPinnedProgress(f);
                    ke5Var.setScaleX(1.0f - (me5Var.d0 * 0.6f));
                    ke5Var.setScaleY(1.0f - (me5Var.d0 * 0.6f));
                    if (me5Var.Y) {
                        me5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                sg5 sg5Var = (sg5) obj;
                if (sg5Var.h != null && (ej1Var = sg5Var.f) != null) {
                    if (z) {
                        ej1Var.setVisibility(4);
                    } else {
                        sg5Var.n.setVisibility(4);
                    }
                    sg5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                xw5 xw5Var = (xw5) obj;
                AnimatorSet animatorSet2 = xw5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        xw5Var.O1.setVisibility(4);
                    }
                    xw5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                hx5 hx5Var = (hx5) obj;
                hx5Var.X1 = z ? 1.0f : 0.0f;
                hx5Var.b.invalidate();
                if (!z) {
                    hx5Var.L1.setVisibility(8);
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
                    ol.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 11:
                ba8 ba8Var = (ba8) obj;
                ba8Var.c.setAlpha(z ? 0.0f : 1.0f);
                ba8Var.a.setAlpha(z ? 0.0f : 0.5f);
                ba8Var.invalidate();
                break;
            case 12:
                sl6 sl6Var = (sl6) obj;
                if (!z) {
                    sl6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = sl6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    sl6Var.M = null;
                    break;
                }
                break;
            case 13:
                v97 v97Var = (v97) obj;
                if (v97Var.getParent() != null) {
                    ((ViewGroup) v97Var.getParent()).removeView(v97Var);
                }
                lt1 lt1Var = (lt1) v97Var;
                x87 x87Var = lt1Var.I.x5;
                if (x87Var != null) {
                    x87Var.x = null;
                }
                if (z) {
                    ol.e3(new kt1(lt1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                p97 p97Var = (p97) obj;
                p97Var.Q = null;
                p97Var.g(z, false);
                break;
            case 15:
                ch7 ch7Var = (ch7) obj;
                ch7Var.e = z ? 1.0f : 0.0f;
                ch7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    ch7Var.c[i].setTranslationX(ol.V1(ch7Var.e, 0, -ol.M(62.0f)));
                    ch7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    ch7Var.c[i].setAlpha(ol.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, ch7Var.e));
                    ch7Var.d[i].setTranslationX(ol.V1(ch7Var.e, 0, -ol.M(62.0f)));
                    ch7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    ch7Var.d[i].setAlpha(ol.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, ch7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((on7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                c28 c28Var = (c28) obj;
                if (!z) {
                    c28Var.T1.setVisibility(8);
                    c28Var.T1.k();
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
                e48 e48Var = (e48) obj;
                TextView textView = e48Var.x;
                b6 b6Var = e48Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(ol.S1(0.8f, 1.0f, f2));
                b6Var.setScaleY(ol.S1(0.8f, 1.0f, f2));
                b6Var.setAlpha(ol.S1(0.0f, 1.0f, f2));
                textView.setScaleX(ol.S1(1.0f, 0.9f, f2));
                textView.setScaleY(ol.S1(1.0f, 0.9f, f2));
                textView.setAlpha(ol.S1(1.0f, 0.0f, f2));
                e48Var.s.setAlpha(ol.S1(0.0f, 1.0f, f2));
                break;
            case 20:
                dd8 dd8Var = (dd8) obj;
                AnimatorSet animatorSet4 = dd8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    dd8Var.L = null;
                    if (!z) {
                        dd8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                ke8 ke8Var = (ke8) obj;
                if (animator.equals(ke8Var.l0)) {
                    if (!z) {
                        ke8Var.a0.setVisibility(4);
                        ke8Var.b0.setVisibility(4);
                    }
                    ke8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                uj8 uj8Var = (uj8) obj;
                ((zn2) uj8Var).E.n1.e();
                if (z) {
                    uj8Var.x.accept(Integer.valueOf(uj8Var.s));
                }
                if (uj8Var.getParent() != null) {
                    ((ViewGroup) uj8Var.getParent()).removeView(uj8Var);
                    break;
                }
                break;
            case 23:
                ((pn8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                up8 up8Var = (up8) obj;
                up8Var.P = z ? 1.0f : 0.0f;
                up8Var.f.invalidate();
                sp8 sp8Var = up8Var.h;
                if (sp8Var != null) {
                    sp8Var.invalidate();
                    break;
                }
                break;
            case 25:
                ix8 ix8Var = (ix8) obj;
                ProfileActivity profileActivity = ix8Var.n;
                if (ix8Var.h) {
                    ira iraVar = profileActivity.U0;
                    if (iraVar != null) {
                        iraVar.setClickable(false);
                    }
                } else {
                    ix8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.i4(false);
                break;
            case 26:
                r29 r29Var = (r29) obj;
                if (!z) {
                    r29Var.f.setVisibility(8);
                    break;
                } else {
                    r29Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((yi9) obj).x.setVisibility(8);
                    break;
                }
                break;
            case 28:
                a2a a2aVar = (a2a) obj;
                if (animator == a2aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    a2aVar.G = f3;
                    a2aVar.setShown(f3);
                    if (!z) {
                        a2aVar.setVisibility(8);
                    }
                    a2aVar.b(true);
                    break;
                }
                break;
            default:
                v3a v3aVar = (v3a) obj;
                v3aVar.w = z ? 1.0f : 0.0f;
                if (v3aVar.T) {
                    v3aVar.O.invalidate();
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
                    ((sl6) obj).W.setVisibility(0);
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
                ix8 ix8Var = (ix8) obj;
                ProfileActivity profileActivity = ix8Var.n;
                ira iraVar = profileActivity.U0;
                if (iraVar != null && !z) {
                    iraVar.setClickable(true);
                }
                profileActivity.X3(true);
                ix8Var.setVisibility(0);
                profileActivity.i4(false);
                break;
            case 26:
                r29 r29Var = (r29) obj;
                ImageView imageView = r29Var.c;
                di2 di2Var = r29Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    di2Var.setAlpha(0.0f);
                    di2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ ai4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public ai4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
