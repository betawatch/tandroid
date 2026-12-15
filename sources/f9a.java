// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f9a extends k9a {
    public final /* synthetic */ int o3;
    public final /* synthetic */ jaa p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9a(jaa jaaVar, Context context, int i) {
        super(jaaVar, context);
        this.p3 = jaaVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        jaa jaaVar = this.p3;
        z8a z8aVar = jaaVar.g0;
        if (i == 0) {
            jaaVar.y1 = false;
            if (jaaVar.a == -1 || z8aVar.getVisibility() != 0 || z8aVar.getTranslationY() <= (-bm.M(51.0f))) {
                return;
            }
            jaaVar.u(z8aVar.getTranslationY() > ((float) (-bm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        int i2;
        jaa jaaVar = this.p3;
        jaaVar.f();
        if (!jaaVar.y1) {
            int H0 = jaaVar.s0.H0();
            ArrayList arrayList = jaaVar.E0;
            SparseIntArray sparseIntArray = jaaVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || jaaVar.D0) ? arrayList.size() + (jaaVar.O0 ? 1 : 0) : 40) && H0 > jaaVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        a44 a44Var = valueAt >= 0 ? (a44) jaaVar.N0.get(valueAt) : null;
                        if (a44Var != null) {
                            boolean z = a44Var.h;
                            ArrayList arrayList2 = a44Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                v14 v14Var = jaaVar.e0;
                                v14Var.j(((v14Var.E == null || !v14Var.b0) ? 0 : 1) + (v14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    jaaVar.e0.j(0, true);
                }
            }
        }
        jaaVar.C();
        bm.W3(jaaVar.f0, jaaVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        jaaVar.l();
    }
}
