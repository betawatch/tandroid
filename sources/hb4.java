// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        mb4Var.Q = z;
        mb4Var.setHost(vecVar instanceof jb4 ? (jb4) vecVar : null);
        if (mb4Var.h0 != 0.0f) {
            mb4Var.h0 = 0.0f;
            mb4Var.invalidate();
        }
        mb4Var.setScrimHidden(false);
        mb4Var.o((z77) hdcVar.H, (ArrayList) hdcVar.I);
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
