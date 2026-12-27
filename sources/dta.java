// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dta extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new dta());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ((eta) view).set(zaeVar.A);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.A == zaeVar2.A;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new eta(context, bqdVar);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }
}
