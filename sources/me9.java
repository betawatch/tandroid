// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me9 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf9 b;

    public /* synthetic */ me9(xf9 xf9Var, byte b) {
        this.a = b;
        this.b = xf9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r14.Y().size() <= 1) goto L27;
     */
    @Override // gfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ccc cccVar;
        byte b = this.a;
        xf9 xf9Var = this.b;
        switch (b) {
            case 0:
                xf9Var.g0((Integer) obj);
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                of9 of9Var = xf9Var.e;
                int i = of9Var.f;
                ArrayList arrayList = of9Var.b;
                HashSet hashSet = of9Var.m;
                ArrayList arrayList2 = of9Var.i;
                HashSet hashSet2 = of9Var.l;
                ArrayList arrayList3 = of9Var.h;
                HashSet hashSet3 = of9Var.k;
                ArrayList arrayList4 = of9Var.g;
                boolean z = false;
                if (i <= 12 && !of9Var.f()) {
                    boolean z2 = of9Var.s;
                    boolean z3 = of9Var.t;
                    boolean z4 = of9Var.u;
                    of9Var.j();
                    boolean z5 = (of9Var.g() && !of9Var.s) || (of9Var.h() && !of9Var.t);
                    of9Var.s = z2;
                    of9Var.t = z3;
                    of9Var.u = z4;
                    if (!z5) {
                        if (arrayList.size() <= 1) {
                            break;
                        }
                    }
                }
                xf9Var.l0(true, true);
                m34 m34Var = xf9Var.h;
                if (m34Var != null && (cccVar = m34Var.g3) != null) {
                    cccVar.O(true);
                    if (booleanValue) {
                        xf9Var.h.y0(0);
                    }
                }
                xf9Var.t0();
                gf9 gf9Var = xf9Var.H;
                if (gf9Var != null) {
                    gf9Var.setSorting(of9Var.q);
                }
                xf9Var.q0();
                gf9 gf9Var2 = xf9Var.I;
                if (gf9Var2 != null && (gf9Var2.getParent() instanceof View)) {
                    ((View) xf9Var.I.getParent()).setVisibility(arrayList.size() > 1 ? 8 : 0);
                }
                if (xf9Var.I != null) {
                    int size = arrayList4.size() - hashSet3.size();
                    xf9Var.I.setValue((size <= 0 || size == arrayList4.size()) ? sc6.M0(2131749963, null) : sc6.H(',', "Gift2ResaleFilterModels", size));
                }
                if (xf9Var.M != null) {
                    int size2 = arrayList3.size() - hashSet2.size();
                    xf9Var.M.setValue((size2 <= 0 || size2 == arrayList3.size()) ? sc6.M0(2131749971, null) : sc6.H(',', "Gift2ResaleFilterBackdrops", size2));
                }
                if (xf9Var.N != null) {
                    int size3 = arrayList2.size() - hashSet.size();
                    xf9Var.N.setValue((size3 <= 0 || size3 == arrayList2.size()) ? sc6.M0(2131749959, null) : sc6.H(',', "Gift2ResaleFilterSymbols", size3));
                }
                if (xf9Var.h != null && xf9Var.Z()) {
                    of9Var.o(false);
                }
                if ((of9Var.z || of9Var.f > 0) && (!hashSet3.isEmpty() || !hashSet2.isEmpty() || !hashSet.isEmpty())) {
                    z = true;
                }
                xf9Var.a.a(z, true);
                break;
            default:
                xf9Var.presentFragment((e) obj);
                break;
        }
    }
}
