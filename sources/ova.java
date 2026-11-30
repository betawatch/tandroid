// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ova extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q58 b;
    public final /* synthetic */ kxa c;

    /* JADX WARN: Multi-variable type inference failed */
    public ova(kxa kxaVar, int i, q58 q58Var) {
        this.c = kxaVar;
        this.a = i;
        this.b = q58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kxa kxaVar = this.c;
        kxaVar.P1();
        uva uvaVar = kxaVar.b2;
        byte b = this.a;
        uvaVar.setVisibility(b == 0 ? 0 : 8);
        kxaVar.n2.setVisibility(b == 1 ? 0 : 8);
        kxaVar.w2.setVisibility(b == 2 ? 0 : 8);
        kxaVar.y2.setVisibility(b == 3 ? 0 : 8);
        kxaVar.C2();
        kxaVar.X2 = null;
        q58 q58Var = this.b;
        if (q58Var != null) {
            q58Var.run();
        }
    }
}
