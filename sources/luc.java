// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class luc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ muc b;

    public /* synthetic */ luc(muc mucVar, byte b) {
        this.a = b;
        this.b = mucVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        muc mucVar = this.b;
        switch (b) {
            case 0:
                mucVar.b.setVisibility(8);
                break;
            default:
                mucVar.c.setVisibility(8);
                break;
        }
    }
}
