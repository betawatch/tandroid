// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ava extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new ava());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        Object obj = htcVar.H;
        if (obj instanceof p99) {
            p99 p99Var = (p99) obj;
            ((cva) view).b(htcVar.m, p99Var.d, p99Var.e, z);
        } else if (obj instanceof cq7) {
            ((cva) view).a(htcVar.m, ((cq7) obj).b, true, z);
        }
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new cva(context);
    }
}
