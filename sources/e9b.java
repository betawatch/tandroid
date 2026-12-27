// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class e9b extends kce {
    public final /* synthetic */ j9b T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9b(j9b j9bVar, pn9 pn9Var, Context context, int i, hy8 hy8Var, bqd bqdVar) {
        super(pn9Var, context, i, 0, true, hy8Var, bqdVar);
        this.T = j9bVar;
    }

    @Override // kce, un9
    public final void t(qo9 qo9Var, int i) {
        super.t(qo9Var, i);
        View view = qo9Var.a;
        if (view instanceof h9b) {
            h9b h9bVar = (h9b) view;
            f9b f9bVar = h9bVar.w;
            boolean W0 = this.T.W0(f9bVar);
            h9bVar.c.f(W0, false);
            h9bVar.r.a(W0, false);
            h9bVar.setOnClickListener(new o59(this, f9bVar, (byte) 19));
        }
    }
}
