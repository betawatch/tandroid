// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c32 extends xkc {
    static {
        xkc.h(new c32());
    }

    public static ykc i(CharSequence charSequence, String str) {
        ykc M = ykc.M(c32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        d32 d32Var = (d32) view;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        d32Var.b.setText(charSequence);
        d32Var.c.setText(charSequence2);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new d32(context, k0cVar);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
