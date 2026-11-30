// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class obb extends zbc {
    public static final /* synthetic */ int c = 0;
    public hr2 b;

    static {
        zbc.h(new obb());
    }

    @Override // zbc
    public final void a(ra9 ra9Var, View view, acc accVar) {
        ((cna) view).l(accVar != null && accVar.h, false);
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        cna cnaVar = (cna) view;
        cnaVar.k(accVar.w, (a77) accVar.H, false);
        cnaVar.i(accVar.e, false);
        cnaVar.l(accVar.h, false);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        if (this.b == null) {
            this.b = new hr2(context, trbVar);
        }
        cna cnaVar = new cna(context, this.b, i);
        cnaVar.x0 = true;
        cnaVar.e0 = true;
        return cnaVar;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.r == accVar2.r && accVar.e == accVar2.e && accVar.C == accVar2.C;
    }
}
