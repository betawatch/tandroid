// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gu4 implements fu4 {
    public final int a;
    public final /* synthetic */ iu4 b;

    public gu4(iu4 iu4Var, int i) {
        this.b = iu4Var;
        this.a = i;
    }

    @Override // fu4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        iu4 iu4Var = this.b;
        et4 et4Var = iu4Var.z;
        int i = this.a;
        if (et4Var == null || i >= 0 || !et4Var.l().T(-1, 0)) {
            return iu4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
