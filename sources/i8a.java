// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i8a extends n8a {
    public final /* synthetic */ int o3;
    public final /* synthetic */ m9a p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8a(m9a m9aVar, Context context, int i) {
        super(m9aVar, context);
        this.p3 = m9aVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        m9a m9aVar = this.p3;
        c8a c8aVar = m9aVar.g0;
        if (i == 0) {
            m9aVar.y1 = false;
            if (m9aVar.a == -1 || c8aVar.getVisibility() != 0 || c8aVar.getTranslationY() <= (-bm.M(51.0f))) {
                return;
            }
            m9aVar.u(c8aVar.getTranslationY() > ((float) (-bm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        int i2;
        m9a m9aVar = this.p3;
        m9aVar.f();
        if (!m9aVar.y1) {
            int H0 = m9aVar.s0.H0();
            ArrayList arrayList = m9aVar.E0;
            SparseIntArray sparseIntArray = m9aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || m9aVar.D0) ? arrayList.size() + (m9aVar.O0 ? 1 : 0) : 40) && H0 > m9aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        o34 o34Var = valueAt >= 0 ? (o34) m9aVar.N0.get(valueAt) : null;
                        if (o34Var != null) {
                            boolean z = o34Var.h;
                            ArrayList arrayList2 = o34Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                k14 k14Var = m9aVar.e0;
                                k14Var.j(((k14Var.E == null || !k14Var.b0) ? 0 : 1) + (k14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    m9aVar.e0.j(0, true);
                }
            }
        }
        m9aVar.C();
        bm.W3(m9aVar.f0, m9aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        m9aVar.l();
    }
}
