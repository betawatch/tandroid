// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d7a extends i7a {
    public final /* synthetic */ int n3;
    public final /* synthetic */ g8a o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7a(g8a g8aVar, Context context, int i) {
        super(g8aVar, context);
        this.o3 = g8aVar;
        this.n3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        g8a g8aVar = this.o3;
        x6a x6aVar = g8aVar.g0;
        if (i == 0) {
            g8aVar.y1 = false;
            if (g8aVar.a == -1 || x6aVar.getVisibility() != 0 || x6aVar.getTranslationY() <= (-pl.M(51.0f))) {
                return;
            }
            g8aVar.u(x6aVar.getTranslationY() > ((float) (-pl.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        int i2;
        g8a g8aVar = this.o3;
        g8aVar.f();
        if (!g8aVar.y1) {
            int H0 = g8aVar.s0.H0();
            ArrayList arrayList = g8aVar.E0;
            SparseIntArray sparseIntArray = g8aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || g8aVar.D0) ? arrayList.size() + (g8aVar.O0 ? 1 : 0) : 40) && H0 > g8aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        g34 g34Var = valueAt >= 0 ? (g34) g8aVar.N0.get(valueAt) : null;
                        if (g34Var != null) {
                            boolean z = g34Var.h;
                            ArrayList arrayList2 = g34Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                b14 b14Var = g8aVar.e0;
                                b14Var.j(((b14Var.E == null || !b14Var.b0) ? 0 : 1) + (b14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    g8aVar.e0.j(0, true);
                }
            }
        }
        g8aVar.C();
        pl.V3(g8aVar.f0, g8aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        g8aVar.l();
    }
}
