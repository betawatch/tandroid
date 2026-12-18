// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l42 extends yqc {
    static {
        yqc.h(new l42());
    }

    public static zqc i(CharSequence charSequence, String str) {
        zqc M = zqc.M(l42.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        m42 m42Var = (m42) view;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        m42Var.b.setText(charSequence);
        m42Var.c.setText(charSequence2);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new m42(context, f6cVar);
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
