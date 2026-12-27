// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ke4 extends yae {
    static {
        yae.h(new ke4());
    }

    public static zae i(String str, CharSequence charSequence, int i) {
        zae M = zae.M(ke4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ((le4) view).a(zaeVar.A, zaeVar.m, zaeVar.n);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new le4(0, bqdVar, context);
    }
}
