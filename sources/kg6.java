// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kg6 extends vg6 {
    public boolean e0;
    public final /* synthetic */ ug6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg6(ug6 ug6Var, Context context, int i, long j, rtb rtbVar, boolean z, boolean z2) {
        super(context, i, j, false, rtbVar, false, z, z2);
        this.f0 = ug6Var;
        this.e0 = true;
    }

    @Override // vg6
    public final void J() {
        this.f0.B0(null);
    }

    @Override // vg6
    public final void N(ArrayList arrayList) {
        int i;
        ug6 ug6Var = this.f0;
        s87 s87Var = ug6Var.J0;
        if (s87Var != null && s87Var.C3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    pg6 pg6Var = (pg6) arrayList.get(i2);
                    if (pg6Var != null && !lhc.D(pg6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                ug6Var.q0 = ((pg6) arrayList.get(0)).a;
            }
            this.e0 = false;
            ug6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
