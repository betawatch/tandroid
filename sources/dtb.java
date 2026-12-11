// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dtb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ftb c;

    public /* synthetic */ dtb(ftb ftbVar, int i, byte b) {
        this.a = b;
        this.c = ftbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        ftb ftbVar = this.c;
        switch (b) {
            case 0:
                ftbVar.r = 0;
                ftbVar.setBackgroundColor(i);
                ftbVar.invalidate();
                break;
            default:
                ftbVar.setBackgroundColor(i);
                ftbVar.r = 0;
                ftbVar.invalidate();
                break;
        }
    }
}
