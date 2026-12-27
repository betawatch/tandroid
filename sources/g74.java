// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g74 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ i94 c;

    public /* synthetic */ g74(i94 i94Var, boolean z, byte b) {
        this.a = b;
        this.c = i94Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i94 i94Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    i94Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    i94Var.H.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
