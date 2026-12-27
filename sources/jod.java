// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jod extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ lod c;

    public /* synthetic */ jod(lod lodVar, int i, byte b) {
        this.a = b;
        this.c = lodVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        lod lodVar = this.c;
        switch (b) {
            case 0:
                lodVar.r = 0;
                lodVar.setBackgroundColor(i);
                lodVar.invalidate();
                break;
            default:
                lodVar.setBackgroundColor(i);
                lodVar.r = 0;
                lodVar.invalidate();
                break;
        }
    }
}
