// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public oq1(oa2 oa2Var, z89 z89Var, int i, View view) {
        this.a = (byte) 1;
        this.e = oa2Var;
        this.c = z89Var;
        this.b = i;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                if (this.b != 0) {
                    ((View) this.d).setTranslationY(0.0f);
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
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) obj;
                ku1Var.l6 = true;
                ((e) ku1Var).fragmentBeginToShow = true;
                ku1Var.Ea = null;
                pm.i3(new ko1(this, (byte) 5), 32L);
                super.onAnimationEnd(animator);
                ku1Var.q1.invalidate();
                ku1Var.q1.setSkipBackgroundDrawing(false);
                ku1Var.Ba = false;
                ku1 ku1Var2 = (ku1) obj2;
                ku1Var2.Da = 0.0f;
                ku1Var2.fragmentView.invalidate();
                ku1Var2.E0.invalidate();
                ku1Var2.Ca = null;
                ku1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                ku1Var.t1.setTranslationY(0.0f);
                ku1Var2.t1.setTranslationY(0.0f);
                ku1Var2.t1.getAvatarImageView().setTranslationY(0.0f);
                ku1Var.t1.getAvatarImageView().setScaleX(1.0f);
                ku1Var.t1.getAvatarImageView().setScaleY(1.0f);
                ku1Var.t1.getAvatarImageView().setAlpha(1.0f);
                ku1Var2.t1.getAvatarImageView().setScaleX(1.0f);
                ku1Var2.t1.getAvatarImageView().setScaleY(1.0f);
                ku1Var2.t1.getAvatarImageView().setAlpha(1.0f);
                kz1 kz1Var = ku1Var2.f1;
                if (kz1Var != null) {
                    kz1Var.setAlpha(1.0f);
                    break;
                }
                break;
            case 1:
                animator.removeAllListeners();
                oa2 oa2Var = (oa2) obj3;
                z89 z89Var = (z89) obj2;
                oa2Var.X(z89Var.a);
                View view = z89Var.a;
                if (view instanceof nb2) {
                    nb2 nb2Var = (nb2) view;
                    if (nb2Var.bc) {
                        nb2Var.bc = false;
                        nb2Var.setVisibility(0);
                    }
                    i57 currentMessagesGroup = nb2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        h57 h57Var = currentMessagesGroup.m;
                        h57Var.n = 1.0f;
                        h57Var.h = 0.0f;
                        h57Var.f = 0.0f;
                        h57Var.g = 0.0f;
                        h57Var.e = 0.0f;
                        h57Var.j = false;
                    }
                }
                if (oa2Var.z.remove(z89Var)) {
                    oa2Var.v(z89Var);
                    oa2Var.G();
                    break;
                }
                break;
            case 2:
                iy4 iy4Var = (iy4) obj3;
                iy4Var.g0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                iy4Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                iy4Var.h.scrollTo(0, this.b);
                iy4Var.H.set(iy4Var.i0);
                iy4Var.requestLayout();
                iy4Var.invalidate();
                break;
            case 3:
                g06 g06Var = (g06) obj3;
                g06Var.K0 = g06Var.L0;
                g06Var.L0 = -1;
                g06Var.J0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == g06Var.N0) {
                    g06Var.N0 = null;
                    break;
                }
                break;
            default:
                q08 q08Var = (q08) obj3;
                q08Var.C0 = q08Var.D0;
                q08Var.D0 = -1;
                q08Var.A0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == q08Var.F0) {
                    q08Var.F0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                super.onAnimationStart(animator);
                i = ((e) ((ku1) obj3)).currentAccount;
                this.b = jq7.f(i).p(null, this.b, true);
                break;
            case 1:
                break;
            case 2:
            default:
                super.onAnimationStart(animator);
                break;
            case 3:
                g06 g06Var = (g06) obj2;
                t08 t08Var = g06Var.P0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b != 2) {
                    x11 currentBrush = g06Var.A0.getCurrentBrush();
                    if (!(currentBrush instanceof r11) && !(currentBrush instanceof t11)) {
                        t08Var.b(0.05f, 1.0f);
                        break;
                    } else {
                        t08Var.b(0.4f, 1.75f);
                        break;
                    }
                } else {
                    g06Var.setTextWeightRange(g06Var.w0);
                    break;
                }
                break;
            case 4:
                q08 q08Var = (q08) obj2;
                t08 t08Var2 = q08Var.H0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b != 2) {
                    x11 currentBrush2 = q08Var.s0.getCurrentBrush();
                    if (!(currentBrush2 instanceof r11) && !(currentBrush2 instanceof t11)) {
                        t08Var2.b(0.05f, 1.0f);
                        break;
                    } else {
                        t08Var2.b(0.4f, 1.75f);
                        break;
                    }
                } else {
                    q08Var.setTextWeightRange(q08Var.n0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ oq1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public oq1(ku1 ku1Var, ku1 ku1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = ku1Var;
        this.c = ku1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
