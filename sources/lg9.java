// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lg9 extends zbc {
    static {
        zbc.h(new lg9());
    }

    public static acc i(String str) {
        acc K = acc.K(lg9.class);
        K.m = str;
        return K;
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((mg9) view).set(accVar.m);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new mg9(context, trbVar);
    }
}
