// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lz8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ProfileActivity c;

    public /* synthetic */ lz8(ProfileActivity profileActivity, boolean z, byte b) {
        this.a = b;
        this.c = profileActivity;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.j0 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        oi5 oi5Var;
        byte b = this.a;
        boolean z = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                profileActivity.D4(z);
                profileActivity.b0.setClickable(true);
                if (z) {
                    tta ttaVar = profileActivity.X0;
                    if (ttaVar.J.getWidth() != 0 && !ttaVar.e.isFocused()) {
                        ttaVar.e.requestFocus();
                        nm.J3(ttaVar.e);
                    }
                }
                profileActivity.k3(true);
                profileActivity.Z1 = null;
                profileActivity.fragmentView.invalidate();
                if (z) {
                    profileActivity.g5 = true;
                    profileActivity.G3();
                    Activity parentActivity = profileActivity.getParentActivity();
                    i = ((e) profileActivity).classGuid;
                    nm.a3(parentActivity, i);
                    profileActivity.S.setPreventMoving(false);
                    break;
                }
                break;
            default:
                if (profileActivity.j0 != null && (oi5Var = profileActivity.k0) != null) {
                    if (!z) {
                        oi5Var.setVisibility(4);
                    }
                    profileActivity.j0 = null;
                    break;
                }
                break;
        }
    }
}
