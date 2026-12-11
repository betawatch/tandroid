// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jb4 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new jb4());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        kb4 kb4Var = (kb4) view;
        kb4Var.a((TLRPC.StickerSetCovered) ggcVar.H, z, ggcVar.u, false);
        kb4Var.f.a(ggcVar.u, false);
        kb4Var.setAddOnClickListener(ggcVar.E);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new kb4(context, ewbVar);
    }
}
