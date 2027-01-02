// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c0a extends g0a {
    public final /* synthetic */ int o3;
    public final /* synthetic */ d1a p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0a(d1a d1aVar, Context context, int i) {
        super(d1aVar, context);
        this.p3 = d1aVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        d1a d1aVar = this.p3;
        wz9 wz9Var = d1aVar.j0;
        if (i == 0) {
            d1aVar.B1 = false;
            if (d1aVar.a == -1 || wz9Var.getVisibility() != 0 || wz9Var.getTranslationY() <= (-pm.M(51.0f))) {
                return;
            }
            d1aVar.t(wz9Var.getTranslationY() > ((float) (-pm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        int i2;
        d1a d1aVar = this.p3;
        d1aVar.f();
        if (!d1aVar.B1) {
            int H0 = d1aVar.v0.H0();
            ArrayList arrayList = d1aVar.H0;
            SparseIntArray sparseIntArray = d1aVar.A0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || d1aVar.G0) ? arrayList.size() + (d1aVar.R0 ? 1 : 0) : 40) && H0 > d1aVar.M0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        x04 x04Var = valueAt >= 0 ? (x04) d1aVar.Q0.get(valueAt) : null;
                        if (x04Var != null) {
                            boolean z = x04Var.h;
                            ArrayList arrayList2 = x04Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                hz3 hz3Var = d1aVar.h0;
                                hz3Var.j(((hz3Var.H == null || !hz3Var.e0) ? 0 : 1) + (hz3Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    d1aVar.h0.j(0, true);
                }
            }
        }
        d1aVar.B();
        pm.Y3(d1aVar.i0, d1aVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        d1aVar.k();
    }
}
