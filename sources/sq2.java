// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class sq2 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new sq2());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        long j = ykcVar.C;
        ((tq2) view).a((int) j, (int) (j >>> 32), ykcVar.k, ykcVar.m, ykcVar.o, ykcVar.r);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new tq2(k0cVar, context, false);
    }
}
