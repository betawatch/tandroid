// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b8a extends g8a {
    public final /* synthetic */ int o3;
    public final /* synthetic */ e9a p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8a(e9a e9aVar, Context context, int i) {
        super(e9aVar, context);
        this.p3 = e9aVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        e9a e9aVar = this.p3;
        v7a v7aVar = e9aVar.g0;
        if (i == 0) {
            e9aVar.y1 = false;
            if (e9aVar.a == -1 || v7aVar.getVisibility() != 0 || v7aVar.getTranslationY() <= (-am.M(51.0f))) {
                return;
            }
            e9aVar.u(v7aVar.getTranslationY() > ((float) (-am.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        int i2;
        e9a e9aVar = this.p3;
        e9aVar.f();
        if (!e9aVar.y1) {
            int H0 = e9aVar.s0.H0();
            ArrayList arrayList = e9aVar.E0;
            SparseIntArray sparseIntArray = e9aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || e9aVar.D0) ? arrayList.size() + (e9aVar.O0 ? 1 : 0) : 40) && H0 > e9aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        m34 m34Var = valueAt >= 0 ? (m34) e9aVar.N0.get(valueAt) : null;
                        if (m34Var != null) {
                            boolean z = m34Var.h;
                            ArrayList arrayList2 = m34Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                i14 i14Var = e9aVar.e0;
                                i14Var.j(((i14Var.E == null || !i14Var.b0) ? 0 : 1) + (i14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    e9aVar.e0.j(0, true);
                }
            }
        }
        e9aVar.C();
        am.W3(e9aVar.f0, e9aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        e9aVar.l();
    }
}
