// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fz4 implements ez4 {
    public final int a;
    public final /* synthetic */ hz4 b;

    public fz4(hz4 hz4Var, int i) {
        this.b = hz4Var;
        this.a = i;
    }

    @Override // ez4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        hz4 hz4Var = this.b;
        ey4 ey4Var = hz4Var.z;
        int i = this.a;
        if (ey4Var == null || i >= 0 || !ey4Var.l().T(-1, 0)) {
            return hz4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
