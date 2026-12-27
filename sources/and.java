// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class and extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ cnd c;

    public /* synthetic */ and(cnd cndVar, int i, byte b) {
        this.a = b;
        this.c = cndVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        cnd cndVar = this.c;
        switch (b) {
            case 0:
                cndVar.r = 0;
                cndVar.setBackgroundColor(i);
                cndVar.invalidate();
                break;
            default:
                cndVar.setBackgroundColor(i);
                cndVar.r = 0;
                cndVar.invalidate();
                break;
        }
    }
}
