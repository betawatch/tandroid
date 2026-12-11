// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class iy8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ iy8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                profileActivity.l6 = null;
                break;
            case 5:
                profileActivity.O1 = false;
                profileActivity.a.P0 = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        y35 y35Var;
        a aVar;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                y35Var = ((e) profileActivity).glassEngine;
                y35Var.g();
                aVar = ((e) profileActivity).actionBar;
                aVar.K(profileActivity.q2 ? 1090519039 : profileActivity.F6 != null ? 553648127 : jwb.w0(jwb.f8, profileActivity.A0), false);
                dy8 dy8Var = profileActivity.f0;
                ImageReceiver imageReceiver = dy8Var.V;
                en m = imageReceiver.m();
                if (m != null) {
                    m.w(dy8Var);
                }
                imageReceiver.f();
                ys5 ys5Var = dy8Var.a0;
                if (ys5Var != null) {
                    ys5Var.a();
                    dy8Var.a0 = null;
                }
                dy8Var.W = 0.0f;
                dy8Var.invalidate();
                profileActivity.I0 = false;
                profileActivity.t4(false);
                break;
            case 1:
                if (profileActivity.l6 != null && !profileActivity.o6) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    profileActivity.m6 = animatorSet;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(profileActivity, profileActivity.p5, 1.0f));
                    profileActivity.m6.setDuration(100L);
                    profileActivity.m6.addListener(new j48(this, (byte) 28));
                    profileActivity.m6.start();
                }
                profileActivity.t4(false);
                profileActivity.l6 = null;
                break;
            case 2:
                super.onAnimationEnd(animator);
                RectF rectF = ProfileActivity.s7;
                profileActivity.Z2(true);
                break;
            case 3:
                AnimatorSet animatorSet2 = profileActivity.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    profileActivity.w = null;
                    break;
                }
                break;
            case 4:
                if (profileActivity.M5 == animator) {
                    profileActivity.M5 = null;
                    break;
                }
                break;
            case 5:
                profileActivity.O1 = false;
                profileActivity.a.P0 = true;
                profileActivity.k2.removeListener(this);
                profileActivity.d1.setBackgroundColor(-16777216);
                profileActivity.Y.setVisibility(8);
                profileActivity.o0.setVisibility(0);
                profileActivity.o0.setAlpha(1.0f);
                break;
            case 6:
                profileActivity.k2.removeListener(this);
                profileActivity.o0.setVisibility(8);
                profileActivity.o0.setAlpha(1.0f);
                break;
            default:
                profileActivity.x0 = null;
                profileActivity.fragmentView.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            case 5:
                RectF rectF = ProfileActivity.s7;
                ProfileActivity profileActivity = this.b;
                profileActivity.E3(false);
                profileActivity.o0.setAnimatedFileMaybe(profileActivity.f0.getImageReceiver().m());
                profileActivity.o0.L();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
