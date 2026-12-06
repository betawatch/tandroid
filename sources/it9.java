// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class it9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new it9());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((kt9) view).d((ql0) yfcVar.H, (ht9) yfcVar.I, yfcVar.s);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        kt9 kt9Var = new kt9(context, nvbVar);
        kt9Var.setBackground(new vn9(svb.w0(svb.d6, nvbVar)));
        return kt9Var;
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
