// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dt2 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new dt2());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        long j = htcVar.C;
        ((et2) view).a((int) j, (int) (j >>> 32), htcVar.k, htcVar.m, htcVar.o, htcVar.r);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new et2(h8cVar, context, false);
    }
}
