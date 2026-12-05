// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fr1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public fr1(pc2 pc2Var, ue9 ue9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = pc2Var;
        this.c = ue9Var;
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
                bw1 bw1Var = (bw1) obj;
                bw1Var.g6 = true;
                ((e) bw1Var).fragmentBeginToShow = true;
                bw1Var.ua = null;
                pl.f3(new bp1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                bw1Var.m1.invalidate();
                bw1Var.m1.setSkipBackgroundDrawing(false);
                bw1Var.ra = false;
                bw1 bw1Var2 = (bw1) obj2;
                bw1Var2.ta = 0.0f;
                bw1Var2.fragmentView.invalidate();
                bw1Var2.A0.invalidate();
                bw1Var2.sa = null;
                bw1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                bw1Var.p1.setTranslationY(0.0f);
                bw1Var2.p1.setTranslationY(0.0f);
                bw1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                bw1Var.p1.getAvatarImageView().setScaleX(1.0f);
                bw1Var.p1.getAvatarImageView().setScaleY(1.0f);
                bw1Var.p1.getAvatarImageView().setAlpha(1.0f);
                bw1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                bw1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                bw1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                x02 x02Var = bw1Var2.b1;
                if (x02Var != null) {
                    x02Var.setAlpha(1.0f);
                    break;
                }
                break;
            case 1:
                animator.removeAllListeners();
                pc2 pc2Var = (pc2) obj3;
                ue9 ue9Var = (ue9) obj2;
                pc2Var.W(ue9Var.a);
                View view = ue9Var.a;
                if (view instanceof ld2) {
                    ld2 ld2Var = (ld2) view;
                    if (ld2Var.Eb) {
                        ld2Var.Eb = false;
                        ld2Var.setVisibility(0);
                    }
                    z87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        y87 y87Var = currentMessagesGroup.m;
                        y87Var.n = 1.0f;
                        y87Var.h = 0.0f;
                        y87Var.f = 0.0f;
                        y87Var.g = 0.0f;
                        y87Var.e = 0.0f;
                        y87Var.j = false;
                    }
                }
                if (pc2Var.z.remove(ue9Var)) {
                    pc2Var.v(ue9Var);
                    pc2Var.G();
                    break;
                }
                break;
            case 2:
                rz4 rz4Var = (rz4) obj3;
                rz4Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                rz4Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                rz4Var.h.scrollTo(0, this.b);
                rz4Var.E.set(rz4Var.f0);
                rz4Var.requestLayout();
                rz4Var.invalidate();
                break;
            case 3:
                d36 d36Var = (d36) obj3;
                d36Var.a1 = d36Var.b1;
                d36Var.b1 = -1;
                d36Var.Z0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == d36Var.d1) {
                    d36Var.d1 = null;
                    break;
                }
                break;
            default:
                j38 j38Var = (j38) obj3;
                j38Var.S0 = j38Var.T0;
                j38Var.T0 = -1;
                j38Var.Q0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == j38Var.V0) {
                    j38Var.V0 = null;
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
                i = ((e) ((bw1) obj3)).currentAccount;
                this.b = rt7.f(i).p(null, this.b, true);
                break;
            case 1:
                break;
            case 2:
            default:
                super.onAnimationStart(animator);
                break;
            case 3:
                d36 d36Var = (d36) obj2;
                m38 m38Var = d36Var.f1;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b != 2) {
                    u11 currentBrush = d36Var.Q0.getCurrentBrush();
                    if (!(currentBrush instanceof o11) && !(currentBrush instanceof q11)) {
                        m38Var.b(0.05f, 1.0f);
                        break;
                    } else {
                        m38Var.b(0.4f, 1.75f);
                        break;
                    }
                } else {
                    d36Var.setTextWeightRange(d36Var.M0);
                    break;
                }
                break;
            case 4:
                j38 j38Var = (j38) obj2;
                m38 m38Var2 = j38Var.X0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b != 2) {
                    u11 currentBrush2 = j38Var.I0.getCurrentBrush();
                    if (!(currentBrush2 instanceof o11) && !(currentBrush2 instanceof q11)) {
                        m38Var2.b(0.05f, 1.0f);
                        break;
                    } else {
                        m38Var2.b(0.4f, 1.75f);
                        break;
                    }
                } else {
                    j38Var.setTextWeightRange(j38Var.D0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fr1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public fr1(bw1 bw1Var, bw1 bw1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = bw1Var;
        this.c = bw1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
