// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class rv9 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new rv9());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        sv9 sv9Var = (sv9) view;
        mn0 mn0Var = (mn0) yrcVar.H;
        qv9 qv9Var = (qv9) yrcVar.I;
        sv9Var.a = mn0Var;
        sv9Var.I = qv9Var;
        sv9Var.c(mn0Var);
        sv9Var.j();
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        sv9 sv9Var = new sv9(i, z6cVar, context);
        sv9Var.setBackground(new hx9(d7c.u0(d7c.X5, z6cVar)));
        return sv9Var;
    }

    @Override // xrc
    public final boolean f() {
        return false;
    }
}
