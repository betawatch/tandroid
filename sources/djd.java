// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
