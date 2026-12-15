// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ej6 extends pj6 {
    public boolean e0;
    public final /* synthetic */ oj6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej6(oj6 oj6Var, Context context, int i, long j, ayb aybVar, boolean z, boolean z2) {
        super(context, i, j, false, aybVar, false, z, z2);
        this.f0 = oj6Var;
        this.e0 = true;
    }

    @Override // pj6
    public final void J() {
        this.f0.C0(null);
    }

    @Override // pj6
    public final void N(ArrayList arrayList) {
        int i;
        oj6 oj6Var = this.f0;
        bb7 bb7Var = oj6Var.J0;
        if (bb7Var != null && bb7Var.E3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    jj6 jj6Var = (jj6) arrayList.get(i2);
                    if (jj6Var != null && !tlc.D(jj6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                oj6Var.q0 = ((jj6) arrayList.get(0)).a;
            }
            this.e0 = false;
            oj6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
