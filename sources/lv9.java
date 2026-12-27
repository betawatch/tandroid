// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lv9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new lv9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        mv9 mv9Var = (mv9) view;
        jn0 jn0Var = (jn0) zaeVar.H;
        kv9 kv9Var = (kv9) zaeVar.I;
        mv9Var.a = jn0Var;
        mv9Var.I = kv9Var;
        mv9Var.c(jn0Var);
        mv9Var.j();
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        mv9 mv9Var = new mv9(i, bqdVar, context);
        mv9Var.setBackground(new cx9(fqd.u0(fqd.X5, bqdVar)));
        return mv9Var;
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
