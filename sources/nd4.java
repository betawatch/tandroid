// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nd4 extends yqc {
    static {
        yqc.h(new nd4());
    }

    public static zqc i(String str, CharSequence charSequence, int i) {
        zqc M = zqc.M(nd4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((od4) view).a(zqcVar.A, zqcVar.m, zqcVar.n);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new od4(0, f6cVar, context);
    }
}
