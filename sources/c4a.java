// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c4a extends h4a {
    public final /* synthetic */ int n3;
    public final /* synthetic */ f5a o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4a(f5a f5aVar, Context context, int i) {
        super(f5aVar, context);
        this.o3 = f5aVar;
        this.n3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        f5a f5aVar = this.o3;
        w3a w3aVar = f5aVar.g0;
        if (i == 0) {
            f5aVar.y1 = false;
            if (f5aVar.a == -1 || w3aVar.getVisibility() != 0 || w3aVar.getTranslationY() <= (-hl.M(51.0f))) {
                return;
            }
            f5aVar.u(w3aVar.getTranslationY() > ((float) (-hl.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        int i2;
        f5a f5aVar = this.o3;
        f5aVar.f();
        if (!f5aVar.y1) {
            int H0 = f5aVar.s0.H0();
            ArrayList arrayList = f5aVar.E0;
            SparseIntArray sparseIntArray = f5aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || f5aVar.D0) ? arrayList.size() + (f5aVar.O0 ? 1 : 0) : 40) && H0 > f5aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        o14 o14Var = valueAt >= 0 ? (o14) f5aVar.N0.get(valueAt) : null;
                        if (o14Var != null) {
                            boolean z = o14Var.h;
                            ArrayList arrayList2 = o14Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                jz3 jz3Var = f5aVar.e0;
                                jz3Var.j(((jz3Var.E == null || !jz3Var.b0) ? 0 : 1) + (jz3Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    f5aVar.e0.j(0, true);
                }
            }
        }
        f5aVar.C();
        hl.U3(f5aVar.f0, f5aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        f5aVar.l();
    }
}
