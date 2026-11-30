// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class pb6 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new pb6());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((qb6) view).set((vb6) accVar.H);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        qb6 qb6Var = new qb6(i, context, false);
        qb6Var.setLayoutParams(new gb9(-2, -2));
        return qb6Var;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.H == accVar2.H;
    }
}
