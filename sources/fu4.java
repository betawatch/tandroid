// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fu4 implements eu4 {
    public final int a;
    public final /* synthetic */ hu4 b;

    public fu4(hu4 hu4Var, int i) {
        this.b = hu4Var;
        this.a = i;
    }

    @Override // eu4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        hu4 hu4Var = this.b;
        dt4 dt4Var = hu4Var.z;
        int i = this.a;
        if (dt4Var == null || i >= 0 || !dt4Var.l().T(-1, 0)) {
            return hu4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
