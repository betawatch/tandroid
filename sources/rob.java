// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rob extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ tob c;

    public /* synthetic */ rob(tob tobVar, int i, byte b) {
        this.a = b;
        this.c = tobVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        tob tobVar = this.c;
        switch (b) {
            case 0:
                tobVar.r = 0;
                tobVar.setBackgroundColor(i);
                tobVar.invalidate();
                break;
            default:
                tobVar.setBackgroundColor(i);
                tobVar.r = 0;
                tobVar.invalidate();
                break;
        }
    }
}
