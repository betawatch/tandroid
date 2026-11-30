// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class te6 extends ef6 {
    public boolean e0;
    public final /* synthetic */ df6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te6(df6 df6Var, Context context, int i, long j, trb trbVar, boolean z, boolean z2) {
        super(context, i, j, false, trbVar, false, z, z2);
        this.f0 = df6Var;
        this.e0 = true;
    }

    @Override // ef6
    public final void J() {
        this.f0.A0(null);
    }

    @Override // ef6
    public final void N(ArrayList arrayList) {
        int i;
        df6 df6Var = this.f0;
        a77 a77Var = df6Var.J0;
        if (a77Var != null && a77Var.C3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ye6 ye6Var = (ye6) arrayList.get(i2);
                    if (ye6Var != null && !jfc.D(ye6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                df6Var.q0 = ((ye6) arrayList.get(0)).a;
            }
            this.e0 = false;
            df6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
