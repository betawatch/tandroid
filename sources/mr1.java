// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mr1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public mr1(cd2 cd2Var, bh9 bh9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = cd2Var;
        this.c = bh9Var;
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
                gw1 gw1Var = (gw1) obj;
                gw1Var.g6 = true;
                ((e) gw1Var).fragmentBeginToShow = true;
                gw1Var.xa = null;
                bm.g3(new hp1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                gw1Var.m1.invalidate();
                gw1Var.m1.setSkipBackgroundDrawing(false);
                gw1Var.ua = false;
                gw1 gw1Var2 = (gw1) obj2;
                gw1Var2.wa = 0.0f;
                gw1Var2.fragmentView.invalidate();
                gw1Var2.A0.invalidate();
                gw1Var2.va = null;
                gw1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                gw1Var.p1.setTranslationY(0.0f);
                gw1Var2.p1.setTranslationY(0.0f);
                gw1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                gw1Var.p1.getAvatarImageView().setScaleX(1.0f);
                gw1Var.p1.getAvatarImageView().setScaleY(1.0f);
                gw1Var.p1.getAvatarImageView().setAlpha(1.0f);
                gw1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                gw1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                gw1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                d12 d12Var = gw1Var2.b1;
                if (d12Var != null) {
                    d12Var.setAlpha(1.0f);
                    break;
                }
                break;
            case 1:
                animator.removeAllListeners();
                cd2 cd2Var = (cd2) obj3;
                bh9 bh9Var = (bh9) obj2;
                cd2Var.W(bh9Var.a);
                View view = bh9Var.a;
                if (view instanceof yd2) {
                    yd2 yd2Var = (yd2) view;
                    if (yd2Var.Gb) {
                        yd2Var.Gb = false;
                        yd2Var.setVisibility(0);
                    }
                    sa7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        ra7 ra7Var = currentMessagesGroup.m;
                        ra7Var.n = 1.0f;
                        ra7Var.h = 0.0f;
                        ra7Var.f = 0.0f;
                        ra7Var.g = 0.0f;
                        ra7Var.e = 0.0f;
                        ra7Var.j = false;
                    }
                }
                if (cd2Var.z.remove(bh9Var)) {
                    cd2Var.v(bh9Var);
                    cd2Var.G();
                    break;
                }
                break;
            case 2:
                m15 m15Var = (m15) obj3;
                m15Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                m15Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                m15Var.h.scrollTo(0, this.b);
                m15Var.E.set(m15Var.f0);
                m15Var.requestLayout();
                m15Var.invalidate();
                break;
            case 3:
                h56 h56Var = (h56) obj3;
                h56Var.H0 = h56Var.I0;
                h56Var.I0 = -1;
                h56Var.G0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == h56Var.K0) {
                    h56Var.K0 = null;
                    break;
                }
                break;
            default:
                o58 o58Var = (o58) obj3;
                o58Var.z0 = o58Var.A0;
                o58Var.A0 = -1;
                o58Var.x0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == o58Var.C0) {
                    o58Var.C0 = null;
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
                i = ((e) ((gw1) obj3)).currentAccount;
                this.b = ov7.f(i).p(null, this.b, true);
                break;
            case 1:
                break;
            case 2:
            default:
                super.onAnimationStart(animator);
                break;
            case 3:
                h56 h56Var = (h56) obj2;
                r58 r58Var = h56Var.M0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b != 2) {
                    e21 currentBrush = h56Var.x0.getCurrentBrush();
                    if (!(currentBrush instanceof y11) && !(currentBrush instanceof a21)) {
                        r58Var.b(0.05f, 1.0f);
                        break;
                    } else {
                        r58Var.b(0.4f, 1.75f);
                        break;
                    }
                } else {
                    h56Var.setTextWeightRange(h56Var.t0);
                    break;
                }
                break;
            case 4:
                o58 o58Var = (o58) obj2;
                r58 r58Var2 = o58Var.E0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b != 2) {
                    e21 currentBrush2 = o58Var.p0.getCurrentBrush();
                    if (!(currentBrush2 instanceof y11) && !(currentBrush2 instanceof a21)) {
                        r58Var2.b(0.05f, 1.0f);
                        break;
                    } else {
                        r58Var2.b(0.4f, 1.75f);
                        break;
                    }
                } else {
                    o58Var.setTextWeightRange(o58Var.k0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mr1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public mr1(gw1 gw1Var, gw1 gw1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = gw1Var;
        this.c = gw1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
