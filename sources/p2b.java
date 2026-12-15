// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class p2b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec8 b;
    public final /* synthetic */ p4b c;

    /* JADX WARN: Multi-variable type inference failed */
    public p2b(p4b p4bVar, int i, ec8 ec8Var) {
        this.c = p4bVar;
        this.a = i;
        this.b = ec8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        p4b p4bVar = this.c;
        p4bVar.L1();
        x2b x2bVar = p4bVar.X1;
        byte b = this.a;
        x2bVar.setVisibility(b == 0 ? 0 : 8);
        p4bVar.m2.setVisibility(b == 1 ? 0 : 8);
        p4bVar.v2.setVisibility(b == 2 ? 0 : 8);
        p4bVar.x2.setVisibility(b == 3 ? 0 : 8);
        p4bVar.y2();
        p4bVar.X2 = null;
        ec8 ec8Var = this.b;
        if (ec8Var != null) {
            ec8Var.run();
        }
    }
}
