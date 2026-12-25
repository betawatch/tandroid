// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class obb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj8 b;
    public final /* synthetic */ ndb c;

    /* JADX WARN: Multi-variable type inference failed */
    public obb(ndb ndbVar, int i, mj8 mj8Var) {
        this.c = ndbVar;
        this.a = i;
        this.b = mj8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ndb ndbVar = this.c;
        ndbVar.O1();
        vbb vbbVar = ndbVar.a2;
        byte b = this.a;
        vbbVar.setVisibility(b == 0 ? 0 : 8);
        ndbVar.p2.setVisibility(b == 1 ? 0 : 8);
        ndbVar.y2.setVisibility(b == 2 ? 0 : 8);
        ndbVar.A2.setVisibility(b == 3 ? 0 : 8);
        ndbVar.F2();
        ndbVar.d3 = null;
        mj8 mj8Var = this.b;
        if (mj8Var != null) {
            mj8Var.run();
        }
    }
}
