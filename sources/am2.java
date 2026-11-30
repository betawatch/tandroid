// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class am2 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new am2());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        view.requestLayout();
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        bm2 bm2Var = new bm2(context, trbVar, (byte) 0);
        bm2Var.setIsSingleCell(true);
        bm2Var.setViewType(35);
        return bm2Var;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d;
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
