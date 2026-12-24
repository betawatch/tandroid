// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kna extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new kna());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        Object obj = ykcVar.H;
        if (obj instanceof x29) {
            x29 x29Var = (x29) obj;
            ((mna) view).b(ykcVar.m, x29Var.d, x29Var.e, z);
        } else if (obj instanceof ck7) {
            ((mna) view).a(ykcVar.m, ((ck7) obj).b, true, z);
        }
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new mna(context);
    }
}
