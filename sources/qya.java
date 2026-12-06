// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qya extends hhc {
    public final /* synthetic */ vya Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qya(vya vyaVar, ce9 ce9Var, Context context, int i, hp8 hp8Var, nvb nvbVar) {
        super(ce9Var, context, i, 0, true, hp8Var, nvbVar);
        this.Q = vyaVar;
    }

    @Override // hhc, ie9
    public final void t(ef9 ef9Var, int i) {
        super.t(ef9Var, i);
        View view = ef9Var.a;
        if (view instanceof tya) {
            tya tyaVar = (tya) view;
            rya ryaVar = tyaVar.w;
            boolean V0 = this.Q.V0(ryaVar);
            tyaVar.c.g(V0, false);
            tyaVar.r.a(V0, false);
            tyaVar.setOnClickListener(new x39(this, ryaVar, (byte) 18));
        }
    }
}
