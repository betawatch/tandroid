// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class mp2 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new mp2());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        long j = hdcVar.C;
        ((np2) view).a((int) j, (int) (j >>> 32), hdcVar.k, hdcVar.m, hdcVar.o, hdcVar.r);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new np2(atbVar, context, false);
    }
}
