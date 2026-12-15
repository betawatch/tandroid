// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kod implements et2, uv3 {
    @Override // et2
    public final Object H(mo2 mo2Var) {
        return new o84(mo2Var.e(bn7.class));
    }

    @Override // uv3
    public final ae0 a(Context context, String str, tv3 tv3Var) {
        ae0 ae0Var = new ae0();
        int a = tv3Var.a(context, str, true);
        ae0Var.b = a;
        if (a != 0) {
            ae0Var.c = 1;
            return ae0Var;
        }
        int b = tv3Var.b(context, str);
        ae0Var.a = b;
        if (b != 0) {
            ae0Var.c = -1;
        }
        return ae0Var;
    }
}
