// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class np6 extends yp6 {
    public boolean h0;
    public final /* synthetic */ xp6 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np6(xp6 xp6Var, Context context, int i, long j, krd krdVar, boolean z, boolean z2) {
        super(context, i, j, false, krdVar, false, z, z2);
        this.i0 = xp6Var;
        this.h0 = true;
    }

    @Override // yp6
    public final void J() {
        this.i0.J0(null);
    }

    @Override // yp6
    public final void N(ArrayList arrayList) {
        int i;
        xp6 xp6Var = this.i0;
        vh7 vh7Var = xp6Var.M0;
        if (vh7Var != null && vh7Var.O3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    sp6 sp6Var = (sp6) arrayList.get(i2);
                    if (sp6Var != null && !zfe.D(sp6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                xp6Var.t0 = ((sp6) arrayList.get(0)).a;
            }
            this.h0 = false;
            xp6Var.Z.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
