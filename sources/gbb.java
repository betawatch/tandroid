// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gbb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj8 b;
    public final /* synthetic */ hdb c;

    /* JADX WARN: Multi-variable type inference failed */
    public gbb(hdb hdbVar, int i, hj8 hj8Var) {
        this.c = hdbVar;
        this.a = i;
        this.b = hj8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hdb hdbVar = this.c;
        hdbVar.O1();
        nbb nbbVar = hdbVar.a2;
        byte b = this.a;
        nbbVar.setVisibility(b == 0 ? 0 : 8);
        hdbVar.p2.setVisibility(b == 1 ? 0 : 8);
        hdbVar.y2.setVisibility(b == 2 ? 0 : 8);
        hdbVar.A2.setVisibility(b == 3 ? 0 : 8);
        hdbVar.F2();
        hdbVar.d3 = null;
        hj8 hj8Var = this.b;
        if (hj8Var != null) {
            hj8Var.run();
        }
    }
}
