// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bj6 extends mj6 {
    public boolean e0;
    public final /* synthetic */ lj6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj6(lj6 lj6Var, Context context, int i, long j, rxb rxbVar, boolean z, boolean z2) {
        super(context, i, j, false, rxbVar, false, z, z2);
        this.f0 = lj6Var;
        this.e0 = true;
    }

    @Override // mj6
    public final void J() {
        this.f0.C0(null);
    }

    @Override // mj6
    public final void N(ArrayList arrayList) {
        int i;
        lj6 lj6Var = this.f0;
        xa7 xa7Var = lj6Var.J0;
        if (xa7Var != null && xa7Var.E3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    gj6 gj6Var = (gj6) arrayList.get(i2);
                    if (gj6Var != null && !klc.D(gj6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                lj6Var.q0 = ((gj6) arrayList.get(0)).a;
            }
            this.e0 = false;
            lj6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
