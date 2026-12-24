// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gba extends lba {
    public final /* synthetic */ int l3;
    public final /* synthetic */ jca m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gba(jca jcaVar, Context context, int i) {
        super(jcaVar, context);
        this.m3 = jcaVar;
        this.l3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        jca jcaVar = this.m3;
        aba abaVar = jcaVar.g0;
        if (i == 0) {
            jcaVar.y1 = false;
            if (jcaVar.a == -1 || abaVar.getVisibility() != 0 || abaVar.getTranslationY() <= (-bm.M(51.0f))) {
                return;
            }
            jcaVar.t(abaVar.getTranslationY() > ((float) (-bm.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        int i2;
        jca jcaVar = this.m3;
        jcaVar.f();
        if (!jcaVar.y1) {
            int H0 = jcaVar.s0.H0();
            ArrayList arrayList = jcaVar.E0;
            SparseIntArray sparseIntArray = jcaVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || jcaVar.D0) ? arrayList.size() + (jcaVar.O0 ? 1 : 0) : 40) && H0 > jcaVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        b44 b44Var = valueAt >= 0 ? (b44) jcaVar.N0.get(valueAt) : null;
                        if (b44Var != null) {
                            boolean z = b44Var.h;
                            ArrayList arrayList2 = b44Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                x14 x14Var = jcaVar.e0;
                                x14Var.j(((x14Var.E == null || !x14Var.b0) ? 0 : 1) + (x14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    jcaVar.e0.j(0, true);
                }
            }
        }
        jcaVar.B();
        bm.X3(jcaVar.f0, jcaVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.l3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        jcaVar.k();
    }
}
