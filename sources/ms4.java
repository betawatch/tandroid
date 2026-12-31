// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ms4 implements ls4 {
    public final int a;
    public final /* synthetic */ os4 b;

    public ms4(os4 os4Var, int i) {
        this.b = os4Var;
        this.a = i;
    }

    @Override // ls4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        os4 os4Var = this.b;
        mr4 mr4Var = os4Var.z;
        int i = this.a;
        if (mr4Var == null || i >= 0 || !mr4Var.l().T(-1, 0)) {
            return os4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
