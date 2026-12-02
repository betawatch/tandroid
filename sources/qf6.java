// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qf6 extends bg6 {
    public boolean e0;
    public final /* synthetic */ ag6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf6(ag6 ag6Var, Context context, int i, long j, atb atbVar, boolean z, boolean z2) {
        super(context, i, j, false, atbVar, false, z, z2);
        this.f0 = ag6Var;
        this.e0 = true;
    }

    @Override // bg6
    public final void J() {
        this.f0.B0(null);
    }

    @Override // bg6
    public final void N(ArrayList arrayList) {
        int i;
        ag6 ag6Var = this.f0;
        z77 z77Var = ag6Var.J0;
        if (z77Var != null && z77Var.C3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vf6 vf6Var = (vf6) arrayList.get(i2);
                    if (vf6Var != null && !rgc.D(vf6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                ag6Var.q0 = ((vf6) arrayList.get(0)).a;
            }
            this.e0 = false;
            ag6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
