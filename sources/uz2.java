// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class uz2 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new uz2());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        r7a r7aVar = (r7a) view;
        r7aVar.w = (TLRPC.TL_help_country) hdcVar.H;
        r7aVar.f();
        r7aVar.setDivider(z);
        r7aVar.c(hdcVar.e, false);
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.J(hdcVar2);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        r7a r7aVar = new r7a(context, atbVar);
        r7aVar.setBackground(null);
        return r7aVar;
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.K(hdcVar2);
    }
}
