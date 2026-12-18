// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bc extends yqc {
    static {
        yqc.h(new bc());
    }

    public static zqc i(int i, int i2, CharSequence charSequence, String str) {
        zqc M = zqc.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = R.drawable.filled_earn_stars;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((cc) view).a(zqcVar.A, zqcVar.k, zqcVar.m, zqcVar.n);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new cc(context, f6cVar);
    }
}
