// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fi6 extends qi6 {
    public boolean e0;
    public final /* synthetic */ pi6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi6(pi6 pi6Var, Context context, int i, long j, ewb ewbVar, boolean z, boolean z2) {
        super(context, i, j, false, ewbVar, false, z, z2);
        this.f0 = pi6Var;
        this.e0 = true;
    }

    @Override // qi6
    public final void J() {
        this.f0.C0(null);
    }

    @Override // qi6
    public final void N(ArrayList arrayList) {
        int i;
        pi6 pi6Var = this.f0;
        ca7 ca7Var = pi6Var.J0;
        if (ca7Var != null && ca7Var.D3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ki6 ki6Var = (ki6) arrayList.get(i2);
                    if (ki6Var != null && !rjc.D(ki6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                pi6Var.q0 = ((ki6) arrayList.get(0)).a;
            }
            this.e0 = false;
            pi6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
