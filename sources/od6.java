// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class od6 extends zd6 {
    public boolean e0;
    public final /* synthetic */ yd6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od6(yd6 yd6Var, Context context, int i, long j, kqb kqbVar, boolean z, boolean z2) {
        super(context, i, j, false, kqbVar, false, z, z2);
        this.f0 = yd6Var;
        this.e0 = true;
    }

    @Override // zd6
    public final void J() {
        this.f0.A0(null);
    }

    @Override // zd6
    public final void N(ArrayList arrayList) {
        int i;
        yd6 yd6Var = this.f0;
        y57 y57Var = yd6Var.J0;
        if (y57Var != null && y57Var.C3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    td6 td6Var = (td6) arrayList.get(i2);
                    if (td6Var != null && !cec.D(td6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                yd6Var.q0 = ((td6) arrayList.get(0)).a;
            }
            this.e0 = false;
            yd6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
