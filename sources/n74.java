// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n74 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ p94 c;

    public /* synthetic */ n74(p94 p94Var, boolean z, byte b) {
        this.a = b;
        this.c = p94Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p94 p94Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    p94Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    p94Var.H.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
