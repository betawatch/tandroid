// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lp6 extends wp6 {
    public boolean h0;
    public final /* synthetic */ vp6 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp6(vp6 vp6Var, Context context, int i, long j, bqd bqdVar, boolean z, boolean z2) {
        super(context, i, j, false, bqdVar, false, z, z2);
        this.i0 = vp6Var;
        this.h0 = true;
    }

    @Override // wp6
    public final void J() {
        this.i0.J0(null);
    }

    @Override // wp6
    public final void N(ArrayList arrayList) {
        int i;
        vp6 vp6Var = this.i0;
        hh7 hh7Var = vp6Var.M0;
        if (hh7Var != null && hh7Var.O3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qp6 qp6Var = (qp6) arrayList.get(i2);
                    if (qp6Var != null && !nee.D(qp6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                vp6Var.t0 = ((qp6) arrayList.get(0)).a;
            }
            this.h0 = false;
            vp6Var.Z.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
