// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class l9a extends q9a {
    public final /* synthetic */ int o3;
    public final /* synthetic */ paa p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9a(paa paaVar, Context context, int i) {
        super(paaVar, context);
        this.p3 = paaVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        paa paaVar = this.p3;
        f9a f9aVar = paaVar.g0;
        if (i == 0) {
            paaVar.y1 = false;
            if (paaVar.a == -1 || f9aVar.getVisibility() != 0 || f9aVar.getTranslationY() <= (-bm.M(51.0f))) {
                return;
            }
            paaVar.u(f9aVar.getTranslationY() > ((float) (-bm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        int i2;
        paa paaVar = this.p3;
        paaVar.f();
        if (!paaVar.y1) {
            int H0 = paaVar.s0.H0();
            ArrayList arrayList = paaVar.E0;
            SparseIntArray sparseIntArray = paaVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || paaVar.D0) ? arrayList.size() + (paaVar.O0 ? 1 : 0) : 40) && H0 > paaVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        d44 d44Var = valueAt >= 0 ? (d44) paaVar.N0.get(valueAt) : null;
                        if (d44Var != null) {
                            boolean z = d44Var.h;
                            ArrayList arrayList2 = d44Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                y14 y14Var = paaVar.e0;
                                y14Var.j(((y14Var.E == null || !y14Var.b0) ? 0 : 1) + (y14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    paaVar.e0.j(0, true);
                }
            }
        }
        paaVar.C();
        bm.W3(paaVar.f0, paaVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        paaVar.l();
    }
}
