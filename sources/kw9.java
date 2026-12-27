// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class kw9 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new kw9());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        lw9 lw9Var = (lw9) view;
        jn0 jn0Var = (jn0) lceVar.H;
        jw9 jw9Var = (jw9) lceVar.I;
        lw9Var.a = jn0Var;
        lw9Var.I = jw9Var;
        lw9Var.c(jn0Var);
        lw9Var.j();
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        lw9 lw9Var = new lw9(i, krdVar, context);
        lw9Var.setBackground(new by9(ord.u0(ord.X5, krdVar)));
        return lw9Var;
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
