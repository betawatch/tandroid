// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class us2 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new us2());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        long j = zaeVar.C;
        ((vs2) view).a((int) j, (int) (j >>> 32), zaeVar.k, zaeVar.m, zaeVar.o, zaeVar.r);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new vs2(bqdVar, context, false);
    }
}
