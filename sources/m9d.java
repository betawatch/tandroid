// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m9d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n9d b;

    public /* synthetic */ m9d(n9d n9dVar, byte b) {
        this.a = b;
        this.b = n9dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n9d n9dVar = this.b;
        switch (b) {
            case 0:
                n9dVar.b.setVisibility(8);
                break;
            default:
                n9dVar.c.setVisibility(8);
                break;
        }
    }
}
