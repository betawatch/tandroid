// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class j32 extends yhc {
    static {
        yhc.h(new j32());
    }

    public static zhc i(CharSequence charSequence, String str) {
        zhc M = zhc.M(j32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new k32(context, rxbVar);
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
