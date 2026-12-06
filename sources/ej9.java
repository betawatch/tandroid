// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej9 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk9 b;

    public /* synthetic */ ej9(pk9 pk9Var, byte b) {
        this.a = b;
        this.b = pk9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r14.a0().size() <= 1) goto L27;
     */
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        hhc hhcVar;
        byte b = this.a;
        pk9 pk9Var = this.b;
        switch (b) {
            case 0:
                pk9Var.i0((Integer) obj);
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                gk9 gk9Var = pk9Var.e;
                int i = gk9Var.f;
                ArrayList arrayList = gk9Var.b;
                HashSet hashSet = gk9Var.m;
                ArrayList arrayList2 = gk9Var.i;
                HashSet hashSet2 = gk9Var.l;
                ArrayList arrayList3 = gk9Var.h;
                HashSet hashSet3 = gk9Var.k;
                ArrayList arrayList4 = gk9Var.g;
                boolean z = false;
                if (i <= 12 && !gk9Var.f()) {
                    boolean z2 = gk9Var.s;
                    boolean z3 = gk9Var.t;
                    boolean z4 = gk9Var.u;
                    gk9Var.j();
                    boolean z5 = (gk9Var.g() && !gk9Var.s) || (gk9Var.h() && !gk9Var.t);
                    gk9Var.s = z2;
                    gk9Var.t = z3;
                    gk9Var.u = z4;
                    if (!z5) {
                        if (arrayList.size() <= 1) {
                            break;
                        }
                    }
                }
                pk9Var.n0(true, true);
                l54 l54Var = pk9Var.h;
                if (l54Var != null && (hhcVar = l54Var.h3) != null) {
                    hhcVar.O(true);
                    if (booleanValue) {
                        pk9Var.h.z0(0);
                    }
                }
                pk9Var.v0();
                yj9 yj9Var = pk9Var.H;
                if (yj9Var != null) {
                    yj9Var.setSorting(gk9Var.q);
                }
                pk9Var.s0();
                yj9 yj9Var2 = pk9Var.I;
                if (yj9Var2 != null && (yj9Var2.getParent() instanceof View)) {
                    ((View) pk9Var.I.getParent()).setVisibility(arrayList.size() > 1 ? 8 : 0);
                }
                if (pk9Var.I != null) {
                    int size = arrayList4.size() - hashSet3.size();
                    pk9Var.I.setValue((size <= 0 || size == arrayList4.size()) ? fg6.M0(2131749964, null) : fg6.H(',', "Gift2ResaleFilterModels", size));
                }
                if (pk9Var.M != null) {
                    int size2 = arrayList3.size() - hashSet2.size();
                    pk9Var.M.setValue((size2 <= 0 || size2 == arrayList3.size()) ? fg6.M0(2131749972, null) : fg6.H(',', "Gift2ResaleFilterBackdrops", size2));
                }
                if (pk9Var.N != null) {
                    int size3 = arrayList2.size() - hashSet.size();
                    pk9Var.N.setValue((size3 <= 0 || size3 == arrayList2.size()) ? fg6.M0(2131749960, null) : fg6.H(',', "Gift2ResaleFilterSymbols", size3));
                }
                if (pk9Var.h != null && pk9Var.b0()) {
                    gk9Var.o(false);
                }
                if ((gk9Var.z || gk9Var.f > 0) && (!hashSet3.isEmpty() || !hashSet2.isEmpty() || !hashSet.isEmpty())) {
                    z = true;
                }
                pk9Var.a.a(z, true);
                break;
            default:
                pk9Var.presentFragment((e) obj);
                break;
        }
    }
}
