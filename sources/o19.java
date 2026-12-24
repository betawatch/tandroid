// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class o19 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ProfileActivity c;

    public /* synthetic */ o19(ProfileActivity profileActivity, boolean z, byte b) {
        this.a = b;
        this.c = profileActivity;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.g0 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        ti5 ti5Var;
        byte b = this.a;
        boolean z = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.g7;
                profileActivity.t4(z);
                profileActivity.Y.setClickable(true);
                if (z) {
                    kxa kxaVar = profileActivity.U0;
                    if (kxaVar.G.getWidth() != 0 && !kxaVar.e.isFocused()) {
                        kxaVar.e.requestFocus();
                        bm.I3(kxaVar.e);
                    }
                }
                profileActivity.b3(true);
                profileActivity.W1 = null;
                profileActivity.fragmentView.invalidate();
                if (z) {
                    profileActivity.Y4 = true;
                    profileActivity.w3();
                    Activity parentActivity = profileActivity.getParentActivity();
                    i = ((e) profileActivity).classGuid;
                    bm.Z2(parentActivity, i);
                    profileActivity.P.setPreventMoving(false);
                    break;
                }
                break;
            default:
                if (profileActivity.g0 != null && (ti5Var = profileActivity.h0) != null) {
                    if (!z) {
                        ti5Var.setVisibility(4);
                    }
                    profileActivity.g0 = null;
                    break;
                }
                break;
        }
    }
}
