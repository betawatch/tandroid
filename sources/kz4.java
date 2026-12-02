// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kz4 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new kz4());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        a8a a8aVar = (a8a) view;
        a8aVar.setUser((TLRPC.User) hdcVar.H);
        a8aVar.c(hdcVar.e, false);
        a8aVar.setDivider(z);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        a8a a8aVar = new a8a(context, false, true, atbVar, false);
        a8aVar.setCellBackgroundVisible(false);
        return a8aVar;
    }
}
