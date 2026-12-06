// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n54 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new n54());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        o54 o54Var = (o54) view;
        o54Var.n = (mkc) yfcVar.H;
        o54Var.r = yfcVar;
        o54Var.b(yfcVar.A, false);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new o54(context, nvbVar);
    }
}
