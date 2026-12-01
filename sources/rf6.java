// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rf6 extends cg6 {
    public boolean e0;
    public final /* synthetic */ bg6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf6(bg6 bg6Var, Context context, int i, long j, ysb ysbVar, boolean z, boolean z2) {
        super(context, i, j, false, ysbVar, false, z, z2);
        this.f0 = bg6Var;
        this.e0 = true;
    }

    @Override // cg6
    public final void J() {
        this.f0.A0(null);
    }

    @Override // cg6
    public final void N(ArrayList arrayList) {
        int i;
        bg6 bg6Var = this.f0;
        a87 a87Var = bg6Var.J0;
        if (a87Var != null && a87Var.C3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wf6 wf6Var = (wf6) arrayList.get(i2);
                    if (wf6Var != null && !ogc.D(wf6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                bg6Var.q0 = ((wf6) arrayList.get(0)).a;
            }
            this.e0 = false;
            bg6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
