// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class je6 extends ue6 {
    public boolean e0;
    public final /* synthetic */ te6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je6(te6 te6Var, Context context, int i, long j, wqb wqbVar, boolean z, boolean z2) {
        super(context, i, j, false, wqbVar, false, z, z2);
        this.f0 = te6Var;
        this.e0 = true;
    }

    @Override // ue6
    public final void J() {
        this.f0.B0(null);
    }

    @Override // ue6
    public final void N(ArrayList arrayList) {
        int i;
        te6 te6Var = this.f0;
        s67 s67Var = te6Var.J0;
        if (s67Var != null && s67Var.C3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    oe6 oe6Var = (oe6) arrayList.get(i2);
                    if (oe6Var != null && !nec.D(oe6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                te6Var.q0 = ((oe6) arrayList.get(0)).a;
            }
            this.e0 = false;
            te6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
