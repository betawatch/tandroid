// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lo6 extends wo6 {
    public boolean h0;
    public final /* synthetic */ vo6 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo6(vo6 vo6Var, Context context, int i, long j, f6c f6cVar, boolean z, boolean z2) {
        super(context, i, j, false, f6cVar, false, z, z2);
        this.i0 = vo6Var;
        this.h0 = true;
    }

    @Override // wo6
    public final void J() {
        this.i0.J0(null);
    }

    @Override // wo6
    public final void N(ArrayList arrayList) {
        int i;
        vo6 vo6Var = this.i0;
        ug7 ug7Var = vo6Var.M0;
        if (ug7Var != null && ug7Var.H3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qo6 qo6Var = (qo6) arrayList.get(i2);
                    if (qo6Var != null && !muc.D(qo6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                vo6Var.t0 = ((qo6) arrayList.get(0)).a;
            }
            this.h0 = false;
            vo6Var.Z.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
