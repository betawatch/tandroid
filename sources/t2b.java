// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class t2b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic8 b;
    public final /* synthetic */ t4b c;

    /* JADX WARN: Multi-variable type inference failed */
    public t2b(t4b t4bVar, int i, ic8 ic8Var) {
        this.c = t4bVar;
        this.a = i;
        this.b = ic8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        t4b t4bVar = this.c;
        t4bVar.L1();
        b3b b3bVar = t4bVar.X1;
        byte b = this.a;
        b3bVar.setVisibility(b == 0 ? 0 : 8);
        t4bVar.m2.setVisibility(b == 1 ? 0 : 8);
        t4bVar.v2.setVisibility(b == 2 ? 0 : 8);
        t4bVar.x2.setVisibility(b == 3 ? 0 : 8);
        t4bVar.y2();
        t4bVar.X2 = null;
        ic8 ic8Var = this.b;
        if (ic8Var != null) {
            ic8Var.run();
        }
    }
}
