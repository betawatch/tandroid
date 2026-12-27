// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a52 extends yae {
    static {
        yae.h(new a52());
    }

    public static zae i(CharSequence charSequence, String str) {
        zae M = zae.M(a52.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        b52 b52Var = (b52) view;
        CharSequence charSequence = zaeVar.m;
        CharSequence charSequence2 = zaeVar.n;
        b52Var.b.setText(charSequence);
        b52Var.c.setText(charSequence2);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new b52(context, bqdVar);
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
