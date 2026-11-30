// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class to2 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new to2());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        long j = accVar.C;
        ((uo2) view).a((int) j, (int) (j >>> 32), accVar.k, accVar.m, accVar.o, accVar.r);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new uo2(trbVar, context, false);
    }
}
