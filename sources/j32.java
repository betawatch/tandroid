// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j32 extends fic {
    static {
        fic.h(new j32());
    }

    public static gic i(CharSequence charSequence, String str) {
        gic M = gic.M(j32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new k32(context, yxbVar);
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
