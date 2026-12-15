// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dj6 extends oj6 {
    public boolean e0;
    public final /* synthetic */ nj6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj6(nj6 nj6Var, Context context, int i, long j, yxb yxbVar, boolean z, boolean z2) {
        super(context, i, j, false, yxbVar, false, z, z2);
        this.f0 = nj6Var;
        this.e0 = true;
    }

    @Override // oj6
    public final void J() {
        this.f0.C0(null);
    }

    @Override // oj6
    public final void N(ArrayList arrayList) {
        int i;
        nj6 nj6Var = this.f0;
        ab7 ab7Var = nj6Var.J0;
        if (ab7Var != null && ab7Var.E3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ij6 ij6Var = (ij6) arrayList.get(i2);
                    if (ij6Var != null && !rlc.D(ij6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                nj6Var.q0 = ((ij6) arrayList.get(0)).a;
            }
            this.e0 = false;
            nj6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
