// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti9 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek9 b;

    public /* synthetic */ ti9(ek9 ek9Var, byte b) {
        this.a = b;
        this.b = ek9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r14.a0().size() <= 1) goto L27;
     */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ahc ahcVar;
        byte b = this.a;
        ek9 ek9Var = this.b;
        switch (b) {
            case 0:
                ek9Var.i0((Integer) obj);
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                vj9 vj9Var = ek9Var.e;
                int i = vj9Var.f;
                ArrayList arrayList = vj9Var.b;
                HashSet hashSet = vj9Var.m;
                ArrayList arrayList2 = vj9Var.i;
                HashSet hashSet2 = vj9Var.l;
                ArrayList arrayList3 = vj9Var.h;
                HashSet hashSet3 = vj9Var.k;
                ArrayList arrayList4 = vj9Var.g;
                boolean z = false;
                if (i <= 12 && !vj9Var.f()) {
                    boolean z2 = vj9Var.s;
                    boolean z3 = vj9Var.t;
                    boolean z4 = vj9Var.u;
                    vj9Var.j();
                    boolean z5 = (vj9Var.g() && !vj9Var.s) || (vj9Var.h() && !vj9Var.t);
                    vj9Var.s = z2;
                    vj9Var.t = z3;
                    vj9Var.u = z4;
                    if (!z5) {
                        if (arrayList.size() <= 1) {
                            break;
                        }
                    }
                }
                ek9Var.n0(true, true);
                h54 h54Var = ek9Var.h;
                if (h54Var != null && (ahcVar = h54Var.g3) != null) {
                    ahcVar.O(true);
                    if (booleanValue) {
                        ek9Var.h.z0(0);
                    }
                }
                ek9Var.v0();
                nj9 nj9Var = ek9Var.H;
                if (nj9Var != null) {
                    nj9Var.setSorting(vj9Var.q);
                }
                ek9Var.s0();
                nj9 nj9Var2 = ek9Var.I;
                if (nj9Var2 != null && (nj9Var2.getParent() instanceof View)) {
                    ((View) ek9Var.I.getParent()).setVisibility(arrayList.size() > 1 ? 8 : 0);
                }
                if (ek9Var.I != null) {
                    int size = arrayList4.size() - hashSet3.size();
                    ek9Var.I.setValue((size <= 0 || size == arrayList4.size()) ? ag6.M0(2131749963, null) : ag6.H(',', "Gift2ResaleFilterModels", size));
                }
                if (ek9Var.M != null) {
                    int size2 = arrayList3.size() - hashSet2.size();
                    ek9Var.M.setValue((size2 <= 0 || size2 == arrayList3.size()) ? ag6.M0(2131749971, null) : ag6.H(',', "Gift2ResaleFilterBackdrops", size2));
                }
                if (ek9Var.N != null) {
                    int size3 = arrayList2.size() - hashSet.size();
                    ek9Var.N.setValue((size3 <= 0 || size3 == arrayList2.size()) ? ag6.M0(2131749959, null) : ag6.H(',', "Gift2ResaleFilterSymbols", size3));
                }
                if (ek9Var.h != null && ek9Var.b0()) {
                    vj9Var.o(false);
                }
                if ((vj9Var.z || vj9Var.f > 0) && (!hashSet3.isEmpty() || !hashSet2.isEmpty() || !hashSet.isEmpty())) {
                    z = true;
                }
                ek9Var.a.a(z, true);
                break;
            default:
                ek9Var.presentFragment((e) obj);
                break;
        }
    }
}
