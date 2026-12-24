// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class rw9 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new rw9());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        sw9 sw9Var = (sw9) view;
        nn0 nn0Var = (nn0) htcVar.H;
        qw9 qw9Var = (qw9) htcVar.I;
        sw9Var.a = nn0Var;
        sw9Var.I = qw9Var;
        sw9Var.c(nn0Var);
        sw9Var.j();
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        sw9 sw9Var = new sw9(i, h8cVar, context);
        sw9Var.setBackground(new iy9(l8c.u0(l8c.X5, h8cVar)));
        return sw9Var;
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
