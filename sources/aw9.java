// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class aw9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new aw9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        bw9 bw9Var = (bw9) view;
        jn0 jn0Var = (jn0) zaeVar.H;
        ux9 ux9Var = (ux9) zaeVar.I;
        bw9Var.a = jn0Var;
        bw9Var.w = ux9Var;
        bw9Var.x = oo6.a0;
        bw9Var.c(jn0Var);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new bw9(context, bqdVar);
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
