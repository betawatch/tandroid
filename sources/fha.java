// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fha extends kha {
    public final /* synthetic */ int p3;
    public final /* synthetic */ iia q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fha(iia iiaVar, Context context, int i) {
        super(iiaVar, context);
        this.q3 = iiaVar;
        this.p3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        iia iiaVar = this.q3;
        zga zgaVar = iiaVar.j0;
        if (i == 0) {
            iiaVar.B1 = false;
            if (iiaVar.a == -1 || zgaVar.getVisibility() != 0 || zgaVar.getTranslationY() <= (-cm.M(51.0f))) {
                return;
            }
            iiaVar.t(zgaVar.getTranslationY() > ((float) (-cm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        int i2;
        iia iiaVar = this.q3;
        iiaVar.f();
        if (!iiaVar.B1) {
            int H0 = iiaVar.v0.H0();
            ArrayList arrayList = iiaVar.H0;
            SparseIntArray sparseIntArray = iiaVar.A0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || iiaVar.G0) ? arrayList.size() + (iiaVar.R0 ? 1 : 0) : 40) && H0 > iiaVar.M0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        w64 w64Var = valueAt >= 0 ? (w64) iiaVar.Q0.get(valueAt) : null;
                        if (w64Var != null) {
                            boolean z = w64Var.h;
                            ArrayList arrayList2 = w64Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                t44 t44Var = iiaVar.h0;
                                t44Var.j(((t44Var.H == null || !t44Var.e0) ? 0 : 1) + (t44Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    iiaVar.h0.j(0, true);
                }
            }
        }
        iiaVar.B();
        cm.W3(iiaVar.i0, iiaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.p3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        iiaVar.k();
    }
}
