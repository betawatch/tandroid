// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ma4 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new ma4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ra4 ra4Var = (ra4) view;
        ra4Var.Q = z;
        ra4Var.setHost(odcVar instanceof oa4 ? (oa4) odcVar : null);
        if (ra4Var.h0 != 0.0f) {
            ra4Var.h0 = 0.0f;
            ra4Var.invalidate();
        }
        ra4Var.setScrimHidden(false);
        ra4Var.o((a77) accVar.H, (ArrayList) accVar.I);
        ra4Var.invalidate();
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return accVar.H == accVar2.H && Objects.equals(accVar.I, accVar2.I) && accVar.j == accVar2.j;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ra4(i, trbVar, context);
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d && accVar.C == accVar2.C;
    }
}
