// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nia extends sia {
    public final /* synthetic */ int o3;
    public final /* synthetic */ pja p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nia(pja pjaVar, Context context, int i) {
        super(pjaVar, context);
        this.p3 = pjaVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        pja pjaVar = this.p3;
        hia hiaVar = pjaVar.j0;
        if (i == 0) {
            pjaVar.B1 = false;
            if (pjaVar.a == -1 || hiaVar.getVisibility() != 0 || hiaVar.getTranslationY() <= (-an.M(51.0f))) {
                return;
            }
            pjaVar.t(hiaVar.getTranslationY() > ((float) (-an.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        int i2;
        pja pjaVar = this.p3;
        pjaVar.f();
        if (!pjaVar.B1) {
            int H0 = pjaVar.v0.H0();
            ArrayList arrayList = pjaVar.H0;
            SparseIntArray sparseIntArray = pjaVar.A0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || pjaVar.G0) ? arrayList.size() + (pjaVar.R0 ? 1 : 0) : 40) && H0 > pjaVar.M0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        x74 x74Var = valueAt >= 0 ? (x74) pjaVar.Q0.get(valueAt) : null;
                        if (x74Var != null) {
                            boolean z = x74Var.h;
                            ArrayList arrayList2 = x74Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                u54 u54Var = pjaVar.h0;
                                u54Var.j(((u54Var.H == null || !u54Var.e0) ? 0 : 1) + (u54Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    pjaVar.h0.j(0, true);
                }
            }
        }
        pjaVar.B();
        an.Y3(pjaVar.i0, pjaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        pjaVar.k();
    }
}
