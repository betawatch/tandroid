// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class f5a extends k5a {
    public final /* synthetic */ int n3;
    public final /* synthetic */ i6a o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5a(i6a i6aVar, Context context, int i) {
        super(i6aVar, context);
        this.o3 = i6aVar;
        this.n3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        i6a i6aVar = this.o3;
        z4a z4aVar = i6aVar.g0;
        if (i == 0) {
            i6aVar.y1 = false;
            if (i6aVar.a == -1 || z4aVar.getVisibility() != 0 || z4aVar.getTranslationY() <= (-gl.M(51.0f))) {
                return;
            }
            i6aVar.u(z4aVar.getTranslationY() > ((float) (-gl.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        int i2;
        i6a i6aVar = this.o3;
        i6aVar.f();
        if (!i6aVar.y1) {
            int H0 = i6aVar.s0.H0();
            ArrayList arrayList = i6aVar.E0;
            SparseIntArray sparseIntArray = i6aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || i6aVar.D0) ? arrayList.size() + (i6aVar.O0 ? 1 : 0) : 40) && H0 > i6aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        k24 k24Var = valueAt >= 0 ? (k24) i6aVar.N0.get(valueAt) : null;
                        if (k24Var != null) {
                            boolean z = k24Var.h;
                            ArrayList arrayList2 = k24Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                f04 f04Var = i6aVar.e0;
                                f04Var.j(((f04Var.E == null || !f04Var.b0) ? 0 : 1) + (f04Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    i6aVar.e0.j(0, true);
                }
            }
        }
        i6aVar.C();
        gl.U3(i6aVar.f0, i6aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        i6aVar.l();
    }
}
