// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh9 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi9 b;

    public /* synthetic */ mh9(xi9 xi9Var, byte b) {
        this.a = b;
        this.b = xi9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r14.a0().size() <= 1) goto L27;
     */
    @Override // pic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        kfc kfcVar;
        byte b = this.a;
        xi9 xi9Var = this.b;
        switch (b) {
            case 0:
                xi9Var.i0((Integer) obj);
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                oi9 oi9Var = xi9Var.e;
                int i = oi9Var.f;
                ArrayList arrayList = oi9Var.b;
                HashSet hashSet = oi9Var.m;
                ArrayList arrayList2 = oi9Var.i;
                HashSet hashSet2 = oi9Var.l;
                ArrayList arrayList3 = oi9Var.h;
                HashSet hashSet3 = oi9Var.k;
                ArrayList arrayList4 = oi9Var.g;
                boolean z = false;
                if (i <= 12 && !oi9Var.f()) {
                    boolean z2 = oi9Var.s;
                    boolean z3 = oi9Var.t;
                    boolean z4 = oi9Var.u;
                    oi9Var.j();
                    boolean z5 = (oi9Var.g() && !oi9Var.s) || (oi9Var.h() && !oi9Var.t);
                    oi9Var.s = z2;
                    oi9Var.t = z3;
                    oi9Var.u = z4;
                    if (!z5) {
                        if (arrayList.size() <= 1) {
                            break;
                        }
                    }
                }
                xi9Var.n0(true, true);
                g54 g54Var = xi9Var.h;
                if (g54Var != null && (kfcVar = g54Var.g3) != null) {
                    kfcVar.O(true);
                    if (booleanValue) {
                        xi9Var.h.z0(0);
                    }
                }
                xi9Var.v0();
                gi9 gi9Var = xi9Var.H;
                if (gi9Var != null) {
                    gi9Var.setSorting(oi9Var.q);
                }
                xi9Var.s0();
                gi9 gi9Var2 = xi9Var.I;
                if (gi9Var2 != null && (gi9Var2.getParent() instanceof View)) {
                    ((View) xi9Var.I.getParent()).setVisibility(arrayList.size() > 1 ? 8 : 0);
                }
                if (xi9Var.I != null) {
                    int size = arrayList4.size() - hashSet3.size();
                    xi9Var.I.setValue((size <= 0 || size == arrayList4.size()) ? of6.M0(2131749963, null) : of6.H(',', "Gift2ResaleFilterModels", size));
                }
                if (xi9Var.M != null) {
                    int size2 = arrayList3.size() - hashSet2.size();
                    xi9Var.M.setValue((size2 <= 0 || size2 == arrayList3.size()) ? of6.M0(2131749971, null) : of6.H(',', "Gift2ResaleFilterBackdrops", size2));
                }
                if (xi9Var.N != null) {
                    int size3 = arrayList2.size() - hashSet.size();
                    xi9Var.N.setValue((size3 <= 0 || size3 == arrayList2.size()) ? of6.M0(2131749959, null) : of6.H(',', "Gift2ResaleFilterSymbols", size3));
                }
                if (xi9Var.h != null && xi9Var.b0()) {
                    oi9Var.o(false);
                }
                if ((oi9Var.z || oi9Var.f > 0) && (!hashSet3.isEmpty() || !hashSet2.isEmpty() || !hashSet.isEmpty())) {
                    z = true;
                }
                xi9Var.a.a(z, true);
                break;
            default:
                xi9Var.presentFragment((e) obj);
                break;
        }
    }
}
