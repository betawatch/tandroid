// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pm6 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new pm6());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((qm6) view).set((vm6) htcVar.H);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        qm6 qm6Var = new qm6(i, context, false);
        qm6Var.setLayoutParams(new hp9(-2, -2));
        return qm6Var;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.H == htcVar2.H;
    }
}
