// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gn9 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new gn9());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        nj7 nj7Var = (nj7) view;
        nj7Var.a((TLObject) htcVar.H, htcVar.A, true);
        nj7Var.setOnClickListener(htcVar.E);
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.C == htcVar2.C;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        nj7 nj7Var = new nj7(context);
        nj7Var.setBackground(l8c.L0(false));
        return nj7Var;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.C == htcVar2.C;
    }
}
