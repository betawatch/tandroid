// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class mcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad8 b;
    public final /* synthetic */ meb c;

    /* JADX WARN: Multi-variable type inference failed */
    public mcb(meb mebVar, int i, ad8 ad8Var) {
        this.c = mebVar;
        this.a = i;
        this.b = ad8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        meb mebVar = this.c;
        mebVar.O1();
        tcb tcbVar = mebVar.a2;
        byte b = this.a;
        tcbVar.setVisibility(b == 0 ? 0 : 8);
        mebVar.p2.setVisibility(b == 1 ? 0 : 8);
        mebVar.y2.setVisibility(b == 2 ? 0 : 8);
        mebVar.A2.setVisibility(b == 3 ? 0 : 8);
        mebVar.F2();
        mebVar.d3 = null;
        ad8 ad8Var = this.b;
        if (ad8Var != null) {
            ad8Var.run();
        }
    }
}
