// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v2a extends a3a {
    public final /* synthetic */ int n3;
    public final /* synthetic */ y3a o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2a(y3a y3aVar, Context context, int i) {
        super(y3aVar, context);
        this.o3 = y3aVar;
        this.n3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        y3a y3aVar = this.o3;
        p2a p2aVar = y3aVar.g0;
        if (i == 0) {
            y3aVar.y1 = false;
            if (y3aVar.a == -1 || p2aVar.getVisibility() != 0 || p2aVar.getTranslationY() <= (-gl.M(51.0f))) {
                return;
            }
            y3aVar.u(p2aVar.getTranslationY() > ((float) (-gl.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        int i2;
        y3a y3aVar = this.o3;
        y3aVar.f();
        if (!y3aVar.y1) {
            int H0 = y3aVar.s0.H0();
            ArrayList arrayList = y3aVar.E0;
            SparseIntArray sparseIntArray = y3aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || y3aVar.D0) ? arrayList.size() + (y3aVar.O0 ? 1 : 0) : 40) && H0 > y3aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        l14 l14Var = valueAt >= 0 ? (l14) y3aVar.N0.get(valueAt) : null;
                        if (l14Var != null) {
                            boolean z = l14Var.h;
                            ArrayList arrayList2 = l14Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                gz3 gz3Var = y3aVar.e0;
                                gz3Var.j(((gz3Var.E == null || !gz3Var.b0) ? 0 : 1) + (gz3Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    y3aVar.e0.j(0, true);
                }
            }
        }
        y3aVar.C();
        gl.U3(y3aVar.f0, y3aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        y3aVar.l();
    }
}
