// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class c19 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ProfileActivity c;

    public /* synthetic */ c19(ProfileActivity profileActivity, boolean z, byte b) {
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
        qi5 qi5Var;
        byte b = this.a;
        boolean z = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                profileActivity.D4(z);
                profileActivity.b0.setClickable(true);
                if (z) {
                    nva nvaVar = profileActivity.X0;
                    if (nvaVar.J.getWidth() != 0 && !nvaVar.e.isFocused()) {
                        nvaVar.e.requestFocus();
                        nm.J3(nvaVar.e);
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
                if (profileActivity.j0 != null && (qi5Var = profileActivity.k0) != null) {
                    if (!z) {
                        qi5Var.setVisibility(4);
                    }
                    profileActivity.j0 = null;
                    break;
                }
                break;
        }
    }
}
