// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bi5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi5 b;

    public /* synthetic */ bi5(fi5 fi5Var, byte b) {
        this.a = b;
        this.b = fi5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fi5 fi5Var = this.b;
        switch (b) {
            case 0:
                fi5Var.d = null;
                na5 na5Var = new na5(this, (byte) 11);
                fi5Var.e = na5Var;
                hm.d3(na5Var, fi5Var.w);
                break;
            default:
                fi5Var.setVisibility(4);
                fi5Var.c = null;
                fi5Var.d = null;
                break;
        }
    }
}
