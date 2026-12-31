// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n4a extends s4a {
    public final /* synthetic */ int o3;
    public final /* synthetic */ q5a p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4a(q5a q5aVar, Context context, int i) {
        super(q5aVar, context);
        this.p3 = q5aVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        q5a q5aVar = this.p3;
        h4a h4aVar = q5aVar.j0;
        if (i == 0) {
            q5aVar.B1 = false;
            if (q5aVar.a == -1 || h4aVar.getVisibility() != 0 || h4aVar.getTranslationY() <= (-pm.M(51.0f))) {
                return;
            }
            q5aVar.t(h4aVar.getTranslationY() > ((float) (-pm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        int i2;
        q5a q5aVar = this.p3;
        q5aVar.f();
        if (!q5aVar.B1) {
            int H0 = q5aVar.v0.H0();
            ArrayList arrayList = q5aVar.H0;
            SparseIntArray sparseIntArray = q5aVar.A0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || q5aVar.G0) ? arrayList.size() + (q5aVar.R0 ? 1 : 0) : 40) && H0 > q5aVar.M0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        o24 o24Var = valueAt >= 0 ? (o24) q5aVar.Q0.get(valueAt) : null;
                        if (o24Var != null) {
                            boolean z = o24Var.h;
                            ArrayList arrayList2 = o24Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                x04 x04Var = q5aVar.h0;
                                x04Var.j(((x04Var.H == null || !x04Var.e0) ? 0 : 1) + (x04Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    q5aVar.h0.j(0, true);
                }
            }
        }
        q5aVar.B();
        pm.Y3(q5aVar.i0, q5aVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        q5aVar.k();
    }
}
