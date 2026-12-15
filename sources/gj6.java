// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gj6 extends rj6 {
    public boolean e0;
    public final /* synthetic */ qj6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj6(qj6 qj6Var, Context context, int i, long j, cyb cybVar, boolean z, boolean z2) {
        super(context, i, j, false, cybVar, false, z, z2);
        this.f0 = qj6Var;
        this.e0 = true;
    }

    @Override // rj6
    public final void J() {
        this.f0.C0(null);
    }

    @Override // rj6
    public final void N(ArrayList arrayList) {
        int i;
        qj6 qj6Var = this.f0;
        db7 db7Var = qj6Var.J0;
        if (db7Var != null && db7Var.E3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    lj6 lj6Var = (lj6) arrayList.get(i2);
                    if (lj6Var != null && !wlc.D(lj6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                qj6Var.q0 = ((lj6) arrayList.get(0)).a;
            }
            this.e0 = false;
            qj6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
