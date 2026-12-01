// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public sq1(cc2 cc2Var, yc9 yc9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = cc2Var;
        this.c = yc9Var;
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
                ov1 ov1Var = (ov1) obj;
                ov1Var.g6 = true;
                ((e) ov1Var).fragmentBeginToShow = true;
                ov1Var.ua = null;
                gl.e3(new no1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                ov1Var.m1.invalidate();
                ov1Var.m1.setSkipBackgroundDrawing(false);
                ov1Var.ra = false;
                ov1 ov1Var2 = (ov1) obj2;
                ov1Var2.ta = 0.0f;
                ov1Var2.fragmentView.invalidate();
                ov1Var2.A0.invalidate();
                ov1Var2.sa = null;
                ov1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                ov1Var.p1.setTranslationY(0.0f);
                ov1Var2.p1.setTranslationY(0.0f);
                ov1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                ov1Var.p1.getAvatarImageView().setScaleX(1.0f);
                ov1Var.p1.getAvatarImageView().setScaleY(1.0f);
                ov1Var.p1.getAvatarImageView().setAlpha(1.0f);
                ov1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                ov1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                ov1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                k02 k02Var = ov1Var2.b1;
                if (k02Var != null) {
                    k02Var.setAlpha(1.0f);
                    break;
                }
                break;
            case 1:
                animator.removeAllListeners();
                cc2 cc2Var = (cc2) obj3;
                yc9 yc9Var = (yc9) obj2;
                cc2Var.W(yc9Var.a);
                View view = yc9Var.a;
                if (view instanceof yc2) {
                    yc2 yc2Var = (yc2) view;
                    if (yc2Var.Bb) {
                        yc2Var.Bb = false;
                        yc2Var.setVisibility(0);
                    }
                    v77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        u77 u77Var = currentMessagesGroup.m;
                        u77Var.n = 1.0f;
                        u77Var.h = 0.0f;
                        u77Var.f = 0.0f;
                        u77Var.g = 0.0f;
                        u77Var.e = 0.0f;
                        u77Var.j = false;
                    }
                }
                if (cc2Var.z.remove(yc9Var)) {
                    cc2Var.v(yc9Var);
                    cc2Var.G();
                    break;
                }
                break;
            case 2:
                oy4 oy4Var = (oy4) obj3;
                oy4Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                oy4Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                oy4Var.h.scrollTo(0, this.b);
                oy4Var.E.set(oy4Var.f0);
                oy4Var.requestLayout();
                oy4Var.invalidate();
                break;
            case 3:
                z16 z16Var = (z16) obj3;
                z16Var.W0 = z16Var.X0;
                z16Var.X0 = -1;
                z16Var.V0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == z16Var.Z0) {
                    z16Var.Z0 = null;
                    break;
                }
                break;
            default:
                l18 l18Var = (l18) obj3;
                l18Var.O0 = l18Var.P0;
                l18Var.P0 = -1;
                l18Var.M0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == l18Var.R0) {
                    l18Var.R0 = null;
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
                i = ((e) ((ov1) obj3)).currentAccount;
                this.b = nr7.f(i).p(null, this.b, true);
                break;
            case 1:
                break;
            case 2:
            default:
                super.onAnimationStart(animator);
                break;
            case 3:
                z16 z16Var = (z16) obj2;
                o18 o18Var = z16Var.b1;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b != 2) {
                    h11 currentBrush = z16Var.M0.getCurrentBrush();
                    if (!(currentBrush instanceof b11) && !(currentBrush instanceof d11)) {
                        o18Var.b(0.05f, 1.0f);
                        break;
                    } else {
                        o18Var.b(0.4f, 1.75f);
                        break;
                    }
                } else {
                    z16Var.setTextWeightRange(z16Var.I0);
                    break;
                }
                break;
            case 4:
                l18 l18Var = (l18) obj2;
                o18 o18Var2 = l18Var.T0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b != 2) {
                    h11 currentBrush2 = l18Var.E0.getCurrentBrush();
                    if (!(currentBrush2 instanceof b11) && !(currentBrush2 instanceof d11)) {
                        o18Var2.b(0.05f, 1.0f);
                        break;
                    } else {
                        o18Var2.b(0.4f, 1.75f);
                        break;
                    }
                } else {
                    l18Var.setTextWeightRange(l18Var.z0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sq1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public sq1(ov1 ov1Var, ov1 ov1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = ov1Var;
        this.c = ov1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
