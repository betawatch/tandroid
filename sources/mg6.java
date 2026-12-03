// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class mg6 extends xg6 {
    public boolean e0;
    public final /* synthetic */ wg6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg6(wg6 wg6Var, Context context, int i, long j, stb stbVar, boolean z, boolean z2) {
        super(context, i, j, false, stbVar, false, z, z2);
        this.f0 = wg6Var;
        this.e0 = true;
    }

    @Override // xg6
    public final void J() {
        this.f0.B0(null);
    }

    @Override // xg6
    public final void N(ArrayList arrayList) {
        int i;
        wg6 wg6Var = this.f0;
        u87 u87Var = wg6Var.J0;
        if (u87Var != null && u87Var.D3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    rg6 rg6Var = (rg6) arrayList.get(i2);
                    if (rg6Var != null && !mhc.D(rg6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                wg6Var.q0 = ((rg6) arrayList.get(0)).a;
            }
            this.e0 = false;
            wg6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
