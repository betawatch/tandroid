// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class gm9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new gm9());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        hm9 hm9Var = (hm9) view;
        ql0 ql0Var = (ql0) yfcVar.H;
        fm9 fm9Var = (fm9) yfcVar.I;
        hm9Var.a = ql0Var;
        hm9Var.F = fm9Var;
        hm9Var.c(ql0Var);
        hm9Var.i();
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        hm9 hm9Var = new hm9(i, nvbVar, context);
        hm9Var.setBackground(new vn9(svb.w0(svb.d6, nvbVar)));
        return hm9Var;
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
