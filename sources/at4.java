// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
