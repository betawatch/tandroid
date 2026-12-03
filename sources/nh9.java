// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh9 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi9 b;

    public /* synthetic */ nh9(yi9 yi9Var, byte b) {
        this.a = b;
        this.b = yi9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r14.a0().size() <= 1) goto L27;
     */
    @Override // qic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        lfc lfcVar;
        byte b = this.a;
        yi9 yi9Var = this.b;
        switch (b) {
            case 0:
                yi9Var.i0((Integer) obj);
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                pi9 pi9Var = yi9Var.e;
                int i = pi9Var.f;
                ArrayList arrayList = pi9Var.b;
                HashSet hashSet = pi9Var.m;
                ArrayList arrayList2 = pi9Var.i;
                HashSet hashSet2 = pi9Var.l;
                ArrayList arrayList3 = pi9Var.h;
                HashSet hashSet3 = pi9Var.k;
                ArrayList arrayList4 = pi9Var.g;
                boolean z = false;
                if (i <= 12 && !pi9Var.f()) {
                    boolean z2 = pi9Var.s;
                    boolean z3 = pi9Var.t;
                    boolean z4 = pi9Var.u;
                    pi9Var.j();
                    boolean z5 = (pi9Var.g() && !pi9Var.s) || (pi9Var.h() && !pi9Var.t);
                    pi9Var.s = z2;
                    pi9Var.t = z3;
                    pi9Var.u = z4;
                    if (!z5) {
                        if (arrayList.size() <= 1) {
                            break;
                        }
                    }
                }
                yi9Var.n0(true, true);
                g54 g54Var = yi9Var.h;
                if (g54Var != null && (lfcVar = g54Var.g3) != null) {
                    lfcVar.O(true);
                    if (booleanValue) {
                        yi9Var.h.z0(0);
                    }
                }
                yi9Var.v0();
                hi9 hi9Var = yi9Var.H;
                if (hi9Var != null) {
                    hi9Var.setSorting(pi9Var.q);
                }
                yi9Var.s0();
                hi9 hi9Var2 = yi9Var.I;
                if (hi9Var2 != null && (hi9Var2.getParent() instanceof View)) {
                    ((View) yi9Var.I.getParent()).setVisibility(arrayList.size() > 1 ? 8 : 0);
                }
                if (yi9Var.I != null) {
                    int size = arrayList4.size() - hashSet3.size();
                    yi9Var.I.setValue((size <= 0 || size == arrayList4.size()) ? pf6.M0(2131749963, null) : pf6.H(',', "Gift2ResaleFilterModels", size));
                }
                if (yi9Var.M != null) {
                    int size2 = arrayList3.size() - hashSet2.size();
                    yi9Var.M.setValue((size2 <= 0 || size2 == arrayList3.size()) ? pf6.M0(2131749971, null) : pf6.H(',', "Gift2ResaleFilterBackdrops", size2));
                }
                if (yi9Var.N != null) {
                    int size3 = arrayList2.size() - hashSet.size();
                    yi9Var.N.setValue((size3 <= 0 || size3 == arrayList2.size()) ? pf6.M0(2131749959, null) : pf6.H(',', "Gift2ResaleFilterSymbols", size3));
                }
                if (yi9Var.h != null && yi9Var.b0()) {
                    pi9Var.o(false);
                }
                if ((pi9Var.z || pi9Var.f > 0) && (!hashSet3.isEmpty() || !hashSet2.isEmpty() || !hashSet.isEmpty())) {
                    z = true;
                }
                yi9Var.a.a(z, true);
                break;
            default:
                yi9Var.presentFragment((e) obj);
                break;
        }
    }
}
