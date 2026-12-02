// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ia4 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new ia4());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ja4 ja4Var = (ja4) view;
        ja4Var.a((TLRPC.StickerSetCovered) hdcVar.H, z, hdcVar.u, false);
        ja4Var.f.a(hdcVar.u, false);
        ja4Var.setAddOnClickListener(hdcVar.E);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new ja4(context, atbVar);
    }
}
