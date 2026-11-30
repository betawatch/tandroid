// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ac extends zbc {
    static {
        zbc.h(new ac());
    }

    public static acc i(int i, String str, String str2) {
        acc K = acc.K(ac.class);
        K.k = i;
        K.m = str;
        K.n = str2;
        return K;
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((bc) view).a(accVar.k, accVar.m, accVar.n);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new bc(trbVar, context, false);
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
