// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e5a extends j5a {
    public final /* synthetic */ int n3;
    public final /* synthetic */ h6a o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5a(h6a h6aVar, Context context, int i) {
        super(h6aVar, context);
        this.o3 = h6aVar;
        this.n3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        h6a h6aVar = this.o3;
        y4a y4aVar = h6aVar.g0;
        if (i == 0) {
            h6aVar.y1 = false;
            if (h6aVar.a == -1 || y4aVar.getVisibility() != 0 || y4aVar.getTranslationY() <= (-gl.M(51.0f))) {
                return;
            }
            h6aVar.u(y4aVar.getTranslationY() > ((float) (-gl.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        int i2;
        h6a h6aVar = this.o3;
        h6aVar.f();
        if (!h6aVar.y1) {
            int H0 = h6aVar.s0.H0();
            ArrayList arrayList = h6aVar.E0;
            SparseIntArray sparseIntArray = h6aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || h6aVar.D0) ? arrayList.size() + (h6aVar.O0 ? 1 : 0) : 40) && H0 > h6aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        l24 l24Var = valueAt >= 0 ? (l24) h6aVar.N0.get(valueAt) : null;
                        if (l24Var != null) {
                            boolean z = l24Var.h;
                            ArrayList arrayList2 = l24Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                g04 g04Var = h6aVar.e0;
                                g04Var.j(((g04Var.E == null || !g04Var.b0) ? 0 : 1) + (g04Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    h6aVar.e0.j(0, true);
                }
            }
        }
        h6aVar.C();
        gl.U3(h6aVar.f0, h6aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        h6aVar.l();
    }
}
