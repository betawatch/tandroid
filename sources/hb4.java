// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hb4 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new hb4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        mb4 mb4Var = (mb4) view;
        mb4Var.R = z;
        mb4Var.setHost(vecVar instanceof jb4 ? (jb4) vecVar : null);
        if (mb4Var.k0 != 0.0f) {
            mb4Var.k0 = 0.0f;
            mb4Var.invalidate();
        }
        mb4Var.setScrimHidden(false);
        mb4Var.r((z77) hdcVar.H, (ArrayList) hdcVar.I);
        mb4Var.invalidate();
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.H == hdcVar2.H && Objects.equals(hdcVar.I, hdcVar2.I) && hdcVar.j == hdcVar2.j;
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new mb4(i, atbVar, context);
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d && hdcVar.C == hdcVar2.C;
    }
}
