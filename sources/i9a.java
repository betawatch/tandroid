// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i9a extends n9a {
    public final /* synthetic */ int o3;
    public final /* synthetic */ maa p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9a(maa maaVar, Context context, int i) {
        super(maaVar, context);
        this.p3 = maaVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        maa maaVar = this.p3;
        c9a c9aVar = maaVar.g0;
        if (i == 0) {
            maaVar.y1 = false;
            if (maaVar.a == -1 || c9aVar.getVisibility() != 0 || c9aVar.getTranslationY() <= (-bm.M(51.0f))) {
                return;
            }
            maaVar.u(c9aVar.getTranslationY() > ((float) (-bm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        int i2;
        maa maaVar = this.p3;
        maaVar.f();
        if (!maaVar.y1) {
            int H0 = maaVar.s0.H0();
            ArrayList arrayList = maaVar.E0;
            SparseIntArray sparseIntArray = maaVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || maaVar.D0) ? arrayList.size() + (maaVar.O0 ? 1 : 0) : 40) && H0 > maaVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        c44 c44Var = valueAt >= 0 ? (c44) maaVar.N0.get(valueAt) : null;
                        if (c44Var != null) {
                            boolean z = c44Var.h;
                            ArrayList arrayList2 = c44Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                x14 x14Var = maaVar.e0;
                                x14Var.j(((x14Var.E == null || !x14Var.b0) ? 0 : 1) + (x14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    maaVar.e0.j(0, true);
                }
            }
        }
        maaVar.C();
        bm.W3(maaVar.f0, maaVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        maaVar.l();
    }
}
