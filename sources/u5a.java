// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u5a extends z5a {
    public final /* synthetic */ int n3;
    public final /* synthetic */ x6a o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5a(x6a x6aVar, Context context, int i) {
        super(x6aVar, context);
        this.o3 = x6aVar;
        this.n3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        x6a x6aVar = this.o3;
        o5a o5aVar = x6aVar.g0;
        if (i == 0) {
            x6aVar.y1 = false;
            if (x6aVar.a == -1 || o5aVar.getVisibility() != 0 || o5aVar.getTranslationY() <= (-ol.M(51.0f))) {
                return;
            }
            x6aVar.u(o5aVar.getTranslationY() > ((float) (-ol.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        int i2;
        x6a x6aVar = this.o3;
        x6aVar.f();
        if (!x6aVar.y1) {
            int H0 = x6aVar.s0.H0();
            ArrayList arrayList = x6aVar.E0;
            SparseIntArray sparseIntArray = x6aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || x6aVar.D0) ? arrayList.size() + (x6aVar.O0 ? 1 : 0) : 40) && H0 > x6aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        f34 f34Var = valueAt >= 0 ? (f34) x6aVar.N0.get(valueAt) : null;
                        if (f34Var != null) {
                            boolean z = f34Var.h;
                            ArrayList arrayList2 = f34Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                a14 a14Var = x6aVar.e0;
                                a14Var.j(((a14Var.E == null || !a14Var.b0) ? 0 : 1) + (a14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    x6aVar.e0.j(0, true);
                }
            }
        }
        x6aVar.C();
        ol.U3(x6aVar.f0, x6aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        x6aVar.l();
    }
}
