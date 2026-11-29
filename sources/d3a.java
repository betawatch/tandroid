// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d3a extends i3a {
    public final /* synthetic */ int n3;
    public final /* synthetic */ g4a o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3a(g4a g4aVar, Context context, int i) {
        super(g4aVar, context);
        this.o3 = g4aVar;
        this.n3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void m0(int i) {
        g4a g4aVar = this.o3;
        x2a x2aVar = g4aVar.g0;
        if (i == 0) {
            g4aVar.y1 = false;
            if (g4aVar.a == -1 || x2aVar.getVisibility() != 0 || x2aVar.getTranslationY() <= (-hm.L(51.0f))) {
                return;
            }
            g4aVar.u(x2aVar.getTranslationY() > ((float) (-hm.L(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        int i2;
        g4a g4aVar = this.o3;
        g4aVar.f();
        if (!g4aVar.y1) {
            int H0 = g4aVar.s0.H0();
            ArrayList arrayList = g4aVar.E0;
            SparseIntArray sparseIntArray = g4aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || g4aVar.D0) ? arrayList.size() + (g4aVar.O0 ? 1 : 0) : 40) && H0 > g4aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        h24 h24Var = valueAt >= 0 ? (h24) g4aVar.N0.get(valueAt) : null;
                        if (h24Var != null) {
                            boolean z = h24Var.h;
                            ArrayList arrayList2 = h24Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                c04 c04Var = g4aVar.e0;
                                c04Var.j(((c04Var.E == null || !c04Var.b0) ? 0 : 1) + (c04Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    g4aVar.e0.j(0, true);
                }
            }
        }
        g4aVar.C();
        hm.T3(g4aVar.f0, g4aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        g4aVar.l();
    }
}
