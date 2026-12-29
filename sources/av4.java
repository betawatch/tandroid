// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class av4 implements zu4 {
    public final int a;
    public final /* synthetic */ cv4 b;

    public av4(cv4 cv4Var, int i) {
        this.b = cv4Var;
        this.a = i;
    }

    @Override // zu4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        cv4 cv4Var = this.b;
        au4 au4Var = cv4Var.z;
        int i = this.a;
        if (au4Var == null || i >= 0 || !au4Var.l().T(-1, 0)) {
            return cv4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
