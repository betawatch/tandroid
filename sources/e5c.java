// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e5c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ g5c c;

    public /* synthetic */ e5c(g5c g5cVar, int i, byte b) {
        this.a = b;
        this.c = g5cVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        g5c g5cVar = this.c;
        switch (b) {
            case 0:
                g5cVar.r = 0;
                g5cVar.setBackgroundColor(i);
                g5cVar.invalidate();
                break;
            default:
                g5cVar.setBackgroundColor(i);
                g5cVar.r = 0;
                g5cVar.invalidate();
                break;
        }
    }
}
