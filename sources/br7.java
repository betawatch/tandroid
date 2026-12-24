// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class br7 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new br7());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        cr7 cr7Var = (cr7) view;
        cr7Var.a(ykcVar.d, ykcVar.A, (hkb) ykcVar.H);
        cr7Var.b(ykcVar.e, false);
        boolean z2 = ykcVar.f;
        if (cr7Var.h != z2) {
            cr7Var.h = z2;
            cr7Var.G.a(z2);
            cr7Var.invalidate();
        }
        cr7Var.setOnCheckboxClick(ykcVar.E);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new cr7(context, k0cVar);
    }
}
