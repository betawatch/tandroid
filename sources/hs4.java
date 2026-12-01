// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hs4 implements gs4 {
    public final int a;
    public final /* synthetic */ js4 b;

    public hs4(js4 js4Var, int i) {
        this.b = js4Var;
        this.a = i;
    }

    @Override // gs4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        js4 js4Var = this.b;
        gr4 gr4Var = js4Var.z;
        int i = this.a;
        if (gr4Var == null || i >= 0 || !gr4Var.l().T(-1, 0)) {
            return js4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
