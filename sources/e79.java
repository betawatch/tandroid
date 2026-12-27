// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e79 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ProfileActivity c;

    public /* synthetic */ e79(ProfileActivity profileActivity, boolean z, byte b) {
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
        xn5 xn5Var;
        byte b = this.a;
        boolean z = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                profileActivity.D4(z);
                profileActivity.b0.setClickable(true);
                if (z) {
                    v3b v3bVar = profileActivity.X0;
                    if (v3bVar.J.getWidth() != 0 && !v3bVar.e.isFocused()) {
                        v3bVar.e.requestFocus();
                        an.J3(v3bVar.e);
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
                    an.a3(parentActivity, i);
                    profileActivity.S.setPreventMoving(false);
                    break;
                }
                break;
            default:
                if (profileActivity.j0 != null && (xn5Var = profileActivity.k0) != null) {
                    if (!z) {
                        xn5Var.setVisibility(4);
                    }
                    profileActivity.j0 = null;
                    break;
                }
                break;
        }
    }
}
