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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lx8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ lx8(ProfileActivity profileActivity, byte b) {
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
        t25 t25Var;
        a aVar;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                t25Var = ((e) profileActivity).glassEngine;
                t25Var.g();
                aVar = ((e) profileActivity).actionBar;
                aVar.K(profileActivity.q2 ? 1090519039 : profileActivity.F6 != null ? 553648127 : svb.w0(svb.f8, profileActivity.A0), false);
                gx8 gx8Var = profileActivity.f0;
                ImageReceiver imageReceiver = gx8Var.V;
                ym m = imageReceiver.m();
                if (m != null) {
                    m.w(gx8Var);
                }
                imageReceiver.f();
                vr5 vr5Var = gx8Var.a0;
                if (vr5Var != null) {
                    vr5Var.a();
                    gx8Var.a0 = null;
                }
                gx8Var.W = 0.0f;
                gx8Var.invalidate();
                profileActivity.I0 = false;
                profileActivity.s4(false);
                break;
            case 1:
                if (profileActivity.l6 != null && !profileActivity.o6) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    profileActivity.m6 = animatorSet;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(profileActivity, profileActivity.p5, 1.0f));
                    profileActivity.m6.setDuration(100L);
                    profileActivity.m6.addListener(new m58(this, (byte) 26));
                    profileActivity.m6.start();
                }
                profileActivity.s4(false);
                profileActivity.l6 = null;
                break;
            case 2:
                super.onAnimationEnd(animator);
                RectF rectF = ProfileActivity.s7;
                profileActivity.Y2(true);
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
                profileActivity.D3(false);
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
