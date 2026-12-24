// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ex9 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new ex9());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((fx9) view).c = (nn0) htcVar.H;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new fx9(context, h8cVar);
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
