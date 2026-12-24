// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        et4 et4Var = hu4Var.z;
        int i = this.a;
        if (et4Var == null || i >= 0 || !et4Var.l().T(-1, 0)) {
            return hu4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
