// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class j9a extends o9a {
    public final /* synthetic */ int o3;
    public final /* synthetic */ naa p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9a(naa naaVar, Context context, int i) {
        super(naaVar, context);
        this.p3 = naaVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        naa naaVar = this.p3;
        d9a d9aVar = naaVar.g0;
        if (i == 0) {
            naaVar.y1 = false;
            if (naaVar.a == -1 || d9aVar.getVisibility() != 0 || d9aVar.getTranslationY() <= (-bm.M(51.0f))) {
                return;
            }
            naaVar.u(d9aVar.getTranslationY() > ((float) (-bm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        int i2;
        naa naaVar = this.p3;
        naaVar.f();
        if (!naaVar.y1) {
            int H0 = naaVar.s0.H0();
            ArrayList arrayList = naaVar.E0;
            SparseIntArray sparseIntArray = naaVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || naaVar.D0) ? arrayList.size() + (naaVar.O0 ? 1 : 0) : 40) && H0 > naaVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        d44 d44Var = valueAt >= 0 ? (d44) naaVar.N0.get(valueAt) : null;
                        if (d44Var != null) {
                            boolean z = d44Var.h;
                            ArrayList arrayList2 = d44Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                y14 y14Var = naaVar.e0;
                                y14Var.j(((y14Var.E == null || !y14Var.b0) ? 0 : 1) + (y14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    naaVar.e0.j(0, true);
                }
            }
        }
        naaVar.C();
        bm.W3(naaVar.f0, naaVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        naaVar.l();
    }
}
