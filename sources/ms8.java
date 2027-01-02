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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ms8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ ms8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                profileActivity.g6 = null;
                break;
            case 4:
                profileActivity.R1 = false;
                profileActivity.a.S0 = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        n15 n15Var;
        a aVar;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                n15Var = ((e) profileActivity).glassEngine;
                n15Var.g();
                aVar = ((e) profileActivity).actionBar;
                aVar.L(profileActivity.t2 ? 1090519039 : profileActivity.B6 != null ? 553648127 : eve.u0(eve.Z7, profileActivity.D0), false);
                js8 js8Var = profileActivity.i0;
                ImageReceiver imageReceiver = js8Var.b0;
                tn l = imageReceiver.l();
                if (l != null) {
                    l.w(js8Var);
                }
                imageReceiver.f();
                xo5 xo5Var = js8Var.d0;
                if (xo5Var != null) {
                    xo5Var.a();
                    js8Var.d0 = null;
                }
                js8Var.c0 = 0.0f;
                js8Var.invalidate();
                profileActivity.L0 = false;
                profileActivity.F4(false);
                break;
            case 1:
                if (profileActivity.g6 != null && !profileActivity.j6) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    profileActivity.h6 = animatorSet;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(profileActivity, profileActivity.y5, 1.0f));
                    profileActivity.h6.setDuration(100L);
                    profileActivity.h6.addListener(new yp8(this, (byte) 2));
                    profileActivity.h6.start();
                }
                profileActivity.F4(false);
                profileActivity.g6 = null;
                break;
            case 2:
                super.onAnimationEnd(animator);
                RectF rectF = ProfileActivity.o7;
                profileActivity.k3(true);
                break;
            case 3:
                AnimatorSet animatorSet2 = profileActivity.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    profileActivity.w = null;
                    break;
                }
                break;
            case 4:
                profileActivity.R1 = false;
                profileActivity.a.S0 = true;
                profileActivity.n2.removeListener(this);
                profileActivity.g1.setBackgroundColor(-16777216);
                profileActivity.b0.setVisibility(8);
                profileActivity.r0.setVisibility(0);
                profileActivity.r0.setAlpha(1.0f);
                break;
            case 5:
                profileActivity.n2.removeListener(this);
                profileActivity.r0.setVisibility(8);
                profileActivity.r0.setAlpha(1.0f);
                break;
            default:
                profileActivity.A0 = null;
                profileActivity.fragmentView.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            case 4:
                RectF rectF = ProfileActivity.o7;
                ProfileActivity profileActivity = this.b;
                profileActivity.Q3(false);
                profileActivity.r0.setAnimatedFileMaybe(profileActivity.i0.getImageReceiver().l());
                profileActivity.r0.L();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
