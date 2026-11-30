// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a22 extends zbc {
    static {
        zbc.h(new a22());
    }

    public static acc i(CharSequence charSequence, String str) {
        acc K = acc.K(a22.class);
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        b22 b22Var = (b22) view;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        b22Var.b.setText(charSequence);
        b22Var.c.setText(charSequence2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new b22(context, trbVar);
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
