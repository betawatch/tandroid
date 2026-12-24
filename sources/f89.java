// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f89 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ProfileActivity c;

    public /* synthetic */ f89(ProfileActivity profileActivity, boolean z, byte b) {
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
        io5 io5Var;
        byte b = this.a;
        boolean z = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                profileActivity.D4(z);
                profileActivity.b0.setClickable(true);
                if (z) {
                    c5b c5bVar = profileActivity.X0;
                    if (c5bVar.J.getWidth() != 0 && !c5bVar.e.isFocused()) {
                        c5bVar.e.requestFocus();
                        cn.I3(c5bVar.e);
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
                    cn.Z2(parentActivity, i);
                    profileActivity.S.setPreventMoving(false);
                    break;
                }
                break;
            default:
                if (profileActivity.j0 != null && (io5Var = profileActivity.k0) != null) {
                    if (!z) {
                        io5Var.setVisibility(4);
                    }
                    profileActivity.j0 = null;
                    break;
                }
                break;
        }
    }
}
