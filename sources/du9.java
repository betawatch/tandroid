// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class du9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new du9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        eu9 eu9Var = (eu9) view;
        vl0 vl0Var = (vl0) ykcVar.H;
        at9 at9Var = (at9) ykcVar.I;
        ArrayList arrayList = eu9Var.E;
        eu9Var.a = vl0Var;
        eu9Var.O = at9Var;
        eu9Var.c(vl0Var);
        if (vl0Var != null) {
            vl0 vl0Var2 = eu9Var.a;
            if (vl0Var2 != null) {
                TL_iv.PageBlock pageBlock = vl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (vl0Var.g == null) {
                vl0Var.g = new a87();
            }
        }
        eu9Var.p();
        eu9Var.w.b();
        if (eu9Var.a0 >= arrayList.size()) {
            eu9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        eu9Var.b0 = 0.0f;
        eu9Var.V.f(true, eu9Var.n() ? 1.0f : 0.0f);
        eu9Var.q(false);
        eu9Var.requestLayout();
        eu9Var.invalidate();
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        eu9 eu9Var = new eu9(context, k0cVar);
        eu9Var.setBackground(new pr9(p0c.u0(p0c.X5, k0cVar)));
        return eu9Var;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d;
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
