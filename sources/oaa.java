// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oaa extends taa {
    public final /* synthetic */ int o3;
    public final /* synthetic */ qba p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oaa(qba qbaVar, Context context, int i) {
        super(qbaVar, context);
        this.p3 = qbaVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        qba qbaVar = this.p3;
        iaa iaaVar = qbaVar.j0;
        if (i == 0) {
            qbaVar.B1 = false;
            if (qbaVar.a == -1 || iaaVar.getVisibility() != 0 || iaaVar.getTranslationY() <= (-nm.M(51.0f))) {
                return;
            }
            qbaVar.t(iaaVar.getTranslationY() > ((float) (-nm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        int i2;
        qba qbaVar = this.p3;
        qbaVar.f();
        if (!qbaVar.B1) {
            int H0 = qbaVar.v0.H0();
            ArrayList arrayList = qbaVar.H0;
            SparseIntArray sparseIntArray = qbaVar.A0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || qbaVar.G0) ? arrayList.size() + (qbaVar.R0 ? 1 : 0) : 40) && H0 > qbaVar.M0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        j44 j44Var = valueAt >= 0 ? (j44) qbaVar.Q0.get(valueAt) : null;
                        if (j44Var != null) {
                            boolean z = j44Var.h;
                            ArrayList arrayList2 = j44Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                r24 r24Var = qbaVar.h0;
                                r24Var.j(((r24Var.H == null || !r24Var.e0) ? 0 : 1) + (r24Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    qbaVar.h0.j(0, true);
                }
            }
        }
        qbaVar.B();
        nm.Y3(qbaVar.i0, qbaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        qbaVar.k();
    }
}
