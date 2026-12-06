// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s03 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new s03());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        y9a y9aVar = (y9a) view;
        y9aVar.w = (TLRPC.TL_help_country) yfcVar.H;
        y9aVar.f();
        y9aVar.setDivider(z);
        y9aVar.c(yfcVar.e, false);
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.J(yfcVar2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        y9a y9aVar = new y9a(context, nvbVar);
        y9aVar.setBackground(null);
        return y9aVar;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.K(yfcVar2);
    }
}
