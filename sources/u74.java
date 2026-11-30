// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u74 extends zbc {
    static {
        zbc.h(new u74());
    }

    public static acc i(String str, CharSequence charSequence, int i) {
        acc K = acc.K(u74.class);
        K.b = false;
        K.A = i;
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((v74) view).a(accVar.A, accVar.m, accVar.n);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new v74(0, trbVar, context);
    }
}
