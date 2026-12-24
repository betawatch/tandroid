// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class up6 extends fq6 {
    public boolean h0;
    public final /* synthetic */ eq6 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up6(eq6 eq6Var, Context context, int i, long j, h8c h8cVar, boolean z, boolean z2) {
        super(context, i, j, false, h8cVar, false, z, z2);
        this.i0 = eq6Var;
        this.h0 = true;
    }

    @Override // fq6
    public final void J() {
        this.i0.J0(null);
    }

    @Override // fq6
    public final void N(ArrayList arrayList) {
        int i;
        eq6 eq6Var = this.i0;
        fi7 fi7Var = eq6Var.M0;
        if (fi7Var != null && fi7Var.O3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zp6 zp6Var = (zp6) arrayList.get(i2);
                    if (zp6Var != null && !uwc.D(zp6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                eq6Var.t0 = ((zp6) arrayList.get(0)).a;
            }
            this.h0 = false;
            eq6Var.Z.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
