// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf9 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh9 b;

    public /* synthetic */ tf9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r14.Z().size() <= 1) goto L27;
     */
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        jdc jdcVar;
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                eh9Var.h0((Integer) obj);
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                vg9 vg9Var = eh9Var.e;
                int i = vg9Var.f;
                ArrayList arrayList = vg9Var.b;
                HashSet hashSet = vg9Var.m;
                ArrayList arrayList2 = vg9Var.i;
                HashSet hashSet2 = vg9Var.l;
                ArrayList arrayList3 = vg9Var.h;
                HashSet hashSet3 = vg9Var.k;
                ArrayList arrayList4 = vg9Var.g;
                boolean z = false;
                if (i <= 12 && !vg9Var.f()) {
                    boolean z2 = vg9Var.s;
                    boolean z3 = vg9Var.t;
                    boolean z4 = vg9Var.u;
                    vg9Var.j();
                    boolean z5 = (vg9Var.g() && !vg9Var.s) || (vg9Var.h() && !vg9Var.t);
                    vg9Var.s = z2;
                    vg9Var.t = z3;
                    vg9Var.u = z4;
                    if (!z5) {
                        if (arrayList.size() <= 1) {
                            break;
                        }
                    }
                }
                eh9Var.m0(true, true);
                p34 p34Var = eh9Var.h;
                if (p34Var != null && (jdcVar = p34Var.g3) != null) {
                    jdcVar.O(true);
                    if (booleanValue) {
                        eh9Var.h.y0(0);
                    }
                }
                eh9Var.u0();
                ng9 ng9Var = eh9Var.H;
                if (ng9Var != null) {
                    ng9Var.setSorting(vg9Var.q);
                }
                eh9Var.r0();
                ng9 ng9Var2 = eh9Var.I;
                if (ng9Var2 != null && (ng9Var2.getParent() instanceof View)) {
                    ((View) eh9Var.I.getParent()).setVisibility(arrayList.size() > 1 ? 8 : 0);
                }
                if (eh9Var.I != null) {
                    int size = arrayList4.size() - hashSet3.size();
                    eh9Var.I.setValue((size <= 0 || size == arrayList4.size()) ? xd6.M0(2131749963, null) : xd6.H(',', "Gift2ResaleFilterModels", size));
                }
                if (eh9Var.M != null) {
                    int size2 = arrayList3.size() - hashSet2.size();
                    eh9Var.M.setValue((size2 <= 0 || size2 == arrayList3.size()) ? xd6.M0(2131749971, null) : xd6.H(',', "Gift2ResaleFilterBackdrops", size2));
                }
                if (eh9Var.N != null) {
                    int size3 = arrayList2.size() - hashSet.size();
                    eh9Var.N.setValue((size3 <= 0 || size3 == arrayList2.size()) ? xd6.M0(2131749959, null) : xd6.H(',', "Gift2ResaleFilterSymbols", size3));
                }
                if (eh9Var.h != null && eh9Var.a0()) {
                    vg9Var.o(false);
                }
                if ((vg9Var.z || vg9Var.f > 0) && (!hashSet3.isEmpty() || !hashSet2.isEmpty() || !hashSet.isEmpty())) {
                    z = true;
                }
                eh9Var.a.a(z, true);
                break;
            default:
                eh9Var.presentFragment((e) obj);
                break;
        }
    }
}
