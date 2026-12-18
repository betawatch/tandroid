// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jta extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new jta());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        Object obj = zqcVar.H;
        if (obj instanceof d89) {
            d89 d89Var = (d89) obj;
            ((lta) view).b(zqcVar.m, d89Var.d, d89Var.e, z);
        } else if (obj instanceof ro7) {
            ((lta) view).a(zqcVar.m, ((ro7) obj).b, true, z);
        }
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new lta(context);
    }
}
