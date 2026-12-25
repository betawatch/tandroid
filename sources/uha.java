// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uha extends zha {
    public final /* synthetic */ int o3;
    public final /* synthetic */ xia p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uha(xia xiaVar, Context context, int i) {
        super(xiaVar, context);
        this.p3 = xiaVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        xia xiaVar = this.p3;
        oha ohaVar = xiaVar.j0;
        if (i == 0) {
            xiaVar.B1 = false;
            if (xiaVar.a == -1 || ohaVar.getVisibility() != 0 || ohaVar.getTranslationY() <= (-cn.M(51.0f))) {
                return;
            }
            xiaVar.t(ohaVar.getTranslationY() > ((float) (-cn.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        int i2;
        xia xiaVar = this.p3;
        xiaVar.f();
        if (!xiaVar.B1) {
            int H0 = xiaVar.v0.H0();
            ArrayList arrayList = xiaVar.H0;
            SparseIntArray sparseIntArray = xiaVar.A0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || xiaVar.G0) ? arrayList.size() + (xiaVar.R0 ? 1 : 0) : 40) && H0 > xiaVar.M0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        b84 b84Var = valueAt >= 0 ? (b84) xiaVar.Q0.get(valueAt) : null;
                        if (b84Var != null) {
                            boolean z = b84Var.h;
                            ArrayList arrayList2 = b84Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                y54 y54Var = xiaVar.h0;
                                y54Var.j(((y54Var.H == null || !y54Var.e0) ? 0 : 1) + (y54Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    xiaVar.h0.j(0, true);
                }
            }
        }
        xiaVar.B();
        cn.X3(xiaVar.i0, xiaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        xiaVar.k();
    }
}
