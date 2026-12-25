// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rp6 extends cq6 {
    public boolean h0;
    public final /* synthetic */ bq6 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp6(bq6 bq6Var, Context context, int i, long j, z6c z6cVar, boolean z, boolean z2) {
        super(context, i, j, false, z6cVar, false, z, z2);
        this.i0 = bq6Var;
        this.h0 = true;
    }

    @Override // cq6
    public final void J() {
        this.i0.J0(null);
    }

    @Override // cq6
    public final void N(ArrayList arrayList) {
        int i;
        bq6 bq6Var = this.i0;
        qh7 qh7Var = bq6Var.M0;
        if (qh7Var != null && qh7Var.O3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wp6 wp6Var = (wp6) arrayList.get(i2);
                    if (wp6Var != null && !lvc.D(wp6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                bq6Var.t0 = ((wp6) arrayList.get(0)).a;
            }
            this.h0 = false;
            bq6Var.Z.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
