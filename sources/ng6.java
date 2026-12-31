// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ng6 extends wg6 {
    public boolean h0;
    public final /* synthetic */ vg6 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng6(vg6 vg6Var, Context context, int i, long j, wue wueVar, boolean z, boolean z2) {
        super(context, i, j, false, wueVar, false, z, z2);
        this.i0 = vg6Var;
        this.h0 = true;
    }

    @Override // wg6
    public final void J() {
        this.i0.J0(null);
    }

    @Override // wg6
    public final void N(ArrayList arrayList) {
        int i;
        vg6 vg6Var = this.i0;
        z77 z77Var = vg6Var.M0;
        if (z77Var != null && z77Var.Q3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qg6 qg6Var = (qg6) arrayList.get(i2);
                    if (qg6Var != null && !iif.D(qg6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                vg6Var.t0 = ((qg6) arrayList.get(0)).a;
            }
            this.h0 = false;
            vg6Var.Z.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
