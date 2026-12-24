// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p2b extends jmc {
    public final /* synthetic */ u2b Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2b(u2b u2bVar, bi9 bi9Var, Context context, int i, ys8 ys8Var, k0c k0cVar) {
        super(bi9Var, context, i, 0, true, ys8Var, k0cVar);
        this.Q = u2bVar;
    }

    @Override // jmc, gi9
    public final void t(cj9 cj9Var, int i) {
        super.t(cj9Var, i);
        View view = cj9Var.a;
        if (view instanceof s2b) {
            s2b s2bVar = (s2b) view;
            q2b q2bVar = s2bVar.w;
            boolean W0 = this.Q.W0(q2bVar);
            s2bVar.c.f(W0, false);
            s2bVar.r.a(W0, false);
            s2bVar.setOnClickListener(new b09(this, q2bVar, (byte) 19));
        }
    }
}
