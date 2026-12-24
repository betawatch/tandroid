// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class kq9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new kq9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((lq9) view).c = (vl0) ykcVar.H;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new lq9(context, k0cVar);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
