// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class at4 implements zs4 {
    public final int a;
    public final /* synthetic */ ct4 b;

    public at4(ct4 ct4Var, int i) {
        this.b = ct4Var;
        this.a = i;
    }

    @Override // zs4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        ct4 ct4Var = this.b;
        zr4 zr4Var = ct4Var.z;
        int i = this.a;
        if (zr4Var == null || i >= 0 || !zr4Var.l().T(-1, 0)) {
            return ct4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
