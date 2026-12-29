// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ck6 extends mk6 {
    public boolean h0;
    public final /* synthetic */ lk6 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck6(lk6 lk6Var, Context context, int i, long j, ule uleVar, boolean z, boolean z2) {
        super(context, i, j, false, uleVar, false, z, z2);
        this.i0 = lk6Var;
        this.h0 = true;
    }

    @Override // mk6
    public final void J() {
        this.i0.J0(null);
    }

    @Override // mk6
    public final void N(ArrayList arrayList) {
        int i;
        lk6 lk6Var = this.i0;
        dc7 dc7Var = lk6Var.M0;
        if (dc7Var != null && dc7Var.Q3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    gk6 gk6Var = (gk6) arrayList.get(i2);
                    if (gk6Var != null && !faf.D(gk6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                lk6Var.t0 = ((gk6) arrayList.get(0)).a;
            }
            this.h0 = false;
            lk6Var.Z.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
