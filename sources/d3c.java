// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d3c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ f3c c;

    public /* synthetic */ d3c(f3c f3cVar, int i, byte b) {
        this.a = b;
        this.c = f3cVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        f3c f3cVar = this.c;
        switch (b) {
            case 0:
                f3cVar.r = 0;
                f3cVar.setBackgroundColor(i);
                f3cVar.invalidate();
                break;
            default:
                f3cVar.setBackgroundColor(i);
                f3cVar.r = 0;
                f3cVar.invalidate();
                break;
        }
    }
}
