// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lg6 extends wg6 {
    public boolean e0;
    public final /* synthetic */ vg6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg6(vg6 vg6Var, Context context, int i, long j, stb stbVar, boolean z, boolean z2) {
        super(context, i, j, false, stbVar, false, z, z2);
        this.f0 = vg6Var;
        this.e0 = true;
    }

    @Override // wg6
    public final void J() {
        this.f0.B0(null);
    }

    @Override // wg6
    public final void N(ArrayList arrayList) {
        int i;
        vg6 vg6Var = this.f0;
        t87 t87Var = vg6Var.J0;
        if (t87Var != null && t87Var.C3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qg6 qg6Var = (qg6) arrayList.get(i2);
                    if (qg6Var != null && !mhc.D(qg6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                vg6Var.q0 = ((qg6) arrayList.get(0)).a;
            }
            this.e0 = false;
            vg6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
