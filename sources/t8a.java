// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t8a extends y8a {
    public final /* synthetic */ int o3;
    public final /* synthetic */ v9a p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8a(v9a v9aVar, Context context, int i) {
        super(v9aVar, context);
        this.p3 = v9aVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        v9a v9aVar = this.p3;
        n8a n8aVar = v9aVar.j0;
        if (i == 0) {
            v9aVar.B1 = false;
            if (v9aVar.a == -1 || n8aVar.getVisibility() != 0 || n8aVar.getTranslationY() <= (-nm.M(51.0f))) {
                return;
            }
            v9aVar.t(n8aVar.getTranslationY() > ((float) (-nm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        int i2;
        v9a v9aVar = this.p3;
        v9aVar.f();
        if (!v9aVar.B1) {
            int H0 = v9aVar.v0.H0();
            ArrayList arrayList = v9aVar.H0;
            SparseIntArray sparseIntArray = v9aVar.A0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || v9aVar.G0) ? arrayList.size() + (v9aVar.R0 ? 1 : 0) : 40) && H0 > v9aVar.M0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        i44 i44Var = valueAt >= 0 ? (i44) v9aVar.Q0.get(valueAt) : null;
                        if (i44Var != null) {
                            boolean z = i44Var.h;
                            ArrayList arrayList2 = i44Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                q24 q24Var = v9aVar.h0;
                                q24Var.j(((q24Var.H == null || !q24Var.e0) ? 0 : 1) + (q24Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    v9aVar.h0.j(0, true);
                }
            }
        }
        v9aVar.B();
        nm.Y3(v9aVar.i0, v9aVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        v9aVar.k();
    }
}
