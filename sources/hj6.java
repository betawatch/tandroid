// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hj6 extends rj6 {
    public boolean h0;
    public final /* synthetic */ qj6 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj6(qj6 qj6Var, Context context, int i, long j, wie wieVar, boolean z, boolean z2) {
        super(context, i, j, false, wieVar, false, z, z2);
        this.i0 = qj6Var;
        this.h0 = true;
    }

    @Override // rj6
    public final void J() {
        this.i0.J0(null);
    }

    @Override // rj6
    public final void N(ArrayList arrayList) {
        int i;
        qj6 qj6Var = this.i0;
        xa7 xa7Var = qj6Var.M0;
        if (xa7Var != null && xa7Var.P3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    lj6 lj6Var = (lj6) arrayList.get(i2);
                    if (lj6Var != null && !n6f.D(lj6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                qj6Var.t0 = ((lj6) arrayList.get(0)).a;
            }
            this.h0 = false;
            qj6Var.Z.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
