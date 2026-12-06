// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o7a extends t7a {
    public final /* synthetic */ int o3;
    public final /* synthetic */ r8a p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7a(r8a r8aVar, Context context, int i) {
        super(r8aVar, context);
        this.p3 = r8aVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        r8a r8aVar = this.p3;
        i7a i7aVar = r8aVar.g0;
        if (i == 0) {
            r8aVar.y1 = false;
            if (r8aVar.a == -1 || i7aVar.getVisibility() != 0 || i7aVar.getTranslationY() <= (-ul.M(51.0f))) {
                return;
            }
            r8aVar.u(i7aVar.getTranslationY() > ((float) (-ul.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        int i2;
        r8a r8aVar = this.p3;
        r8aVar.f();
        if (!r8aVar.y1) {
            int H0 = r8aVar.s0.H0();
            ArrayList arrayList = r8aVar.E0;
            SparseIntArray sparseIntArray = r8aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || r8aVar.D0) ? arrayList.size() + (r8aVar.O0 ? 1 : 0) : 40) && H0 > r8aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        k34 k34Var = valueAt >= 0 ? (k34) r8aVar.N0.get(valueAt) : null;
                        if (k34Var != null) {
                            boolean z = k34Var.h;
                            ArrayList arrayList2 = k34Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                f14 f14Var = r8aVar.e0;
                                f14Var.j(((f14Var.E == null || !f14Var.b0) ? 0 : 1) + (f14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    r8aVar.e0.j(0, true);
                }
            }
        }
        r8aVar.C();
        ul.V3(r8aVar.f0, r8aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        r8aVar.l();
    }
}
