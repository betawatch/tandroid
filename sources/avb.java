// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class avb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ cvb c;

    public /* synthetic */ avb(cvb cvbVar, int i, byte b) {
        this.a = b;
        this.c = cvbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        cvb cvbVar = this.c;
        switch (b) {
            case 0:
                cvbVar.r = 0;
                cvbVar.setBackgroundColor(i);
                cvbVar.invalidate();
                break;
            default:
                cvbVar.setBackgroundColor(i);
                cvbVar.r = 0;
                cvbVar.invalidate();
                break;
        }
    }
}
