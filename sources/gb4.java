// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gb4 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new gb4());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        hb4 hb4Var = (hb4) view;
        hb4Var.a((TLRPC.StickerSetCovered) yfcVar.H, z, yfcVar.u, false);
        hb4Var.f.a(yfcVar.u, false);
        hb4Var.setAddOnClickListener(yfcVar.E);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new hb4(context, nvbVar);
    }
}
