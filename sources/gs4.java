// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gs4 implements fs4 {
    public final int a;
    public final /* synthetic */ is4 b;

    public gs4(is4 is4Var, int i) {
        this.b = is4Var;
        this.a = i;
    }

    @Override // fs4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        is4 is4Var = this.b;
        fr4 fr4Var = is4Var.z;
        int i = this.a;
        if (fr4Var == null || i >= 0 || !fr4Var.l().T(-1, 0)) {
            return is4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
