// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class nbd extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new nbd());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((obd) view).a(zqcVar.k, zqcVar.m, zqcVar.n);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new obd(context, f6cVar);
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }

    @Override // yqc
    public final boolean g() {
        return true;
    }
}
