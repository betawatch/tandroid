// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v2b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc8 b;
    public final /* synthetic */ v4b c;

    /* JADX WARN: Multi-variable type inference failed */
    public v2b(v4b v4bVar, int i, kc8 kc8Var) {
        this.c = v4bVar;
        this.a = i;
        this.b = kc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        v4b v4bVar = this.c;
        v4bVar.L1();
        d3b d3bVar = v4bVar.X1;
        byte b = this.a;
        d3bVar.setVisibility(b == 0 ? 0 : 8);
        v4bVar.m2.setVisibility(b == 1 ? 0 : 8);
        v4bVar.v2.setVisibility(b == 2 ? 0 : 8);
        v4bVar.x2.setVisibility(b == 3 ? 0 : 8);
        v4bVar.y2();
        v4bVar.X2 = null;
        kc8 kc8Var = this.b;
        if (kc8Var != null) {
            kc8Var.run();
        }
    }
}
