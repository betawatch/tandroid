// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class djd implements wr2, cu3 {
    @Override // wr2
    public final Object X(dn2 dn2Var) {
        return new w64(dn2Var.c(xj7.class));
    }

    @Override // cu3
    public final bd0 a(Context context, String str, bu3 bu3Var) {
        bd0 bd0Var = new bd0();
        int a = bu3Var.a(context, str, true);
        bd0Var.b = a;
        if (a != 0) {
            bd0Var.c = 1;
            return bd0Var;
        }
        int b = bu3Var.b(context, str);
        bd0Var.a = b;
        if (b != 0) {
            bd0Var.c = -1;
        }
        return bd0Var;
    }
}
