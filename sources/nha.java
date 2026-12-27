// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nha extends sha {
    public final /* synthetic */ int o3;
    public final /* synthetic */ pia p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nha(pia piaVar, Context context, int i) {
        super(piaVar, context);
        this.p3 = piaVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        pia piaVar = this.p3;
        hha hhaVar = piaVar.j0;
        if (i == 0) {
            piaVar.B1 = false;
            if (piaVar.a == -1 || hhaVar.getVisibility() != 0 || hhaVar.getTranslationY() <= (-an.M(51.0f))) {
                return;
            }
            piaVar.t(hhaVar.getTranslationY() > ((float) (-an.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        int i2;
        pia piaVar = this.p3;
        piaVar.f();
        if (!piaVar.B1) {
            int H0 = piaVar.v0.H0();
            ArrayList arrayList = piaVar.H0;
            SparseIntArray sparseIntArray = piaVar.A0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || piaVar.G0) ? arrayList.size() + (piaVar.R0 ? 1 : 0) : 40) && H0 > piaVar.M0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        w74 w74Var = valueAt >= 0 ? (w74) piaVar.Q0.get(valueAt) : null;
                        if (w74Var != null) {
                            boolean z = w74Var.h;
                            ArrayList arrayList2 = w74Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                t54 t54Var = piaVar.h0;
                                t54Var.j(((t54Var.H == null || !t54Var.e0) ? 0 : 1) + (t54Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    piaVar.h0.j(0, true);
                }
            }
        }
        piaVar.B();
        an.Y3(piaVar.i0, piaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        piaVar.k();
    }
}
