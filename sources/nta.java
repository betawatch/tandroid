// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nta extends ccc {
    public final /* synthetic */ sta Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nta(sta staVar, l99 l99Var, Context context, int i, jl8 jl8Var, kqb kqbVar) {
        super(l99Var, context, i, 0, true, jl8Var, kqbVar);
        this.Q = staVar;
    }

    @Override // ccc, r99
    public final void t(na9 na9Var, int i) {
        super.t(na9Var, i);
        View view = na9Var.a;
        if (view instanceof qta) {
            qta qtaVar = (qta) view;
            ota otaVar = qtaVar.w;
            boolean b1 = this.Q.b1(otaVar);
            qtaVar.c.f(b1, false);
            qtaVar.r.a(b1, false);
            qtaVar.setOnClickListener(new sz8(this, otaVar, (byte) 16));
        }
    }
}
