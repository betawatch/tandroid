// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kxc extends gtc {
    static {
        gtc.h(new kxc());
    }

    public static htc i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        htc M = htc.M(kxc.class);
        M.H = tLObject;
        M.y = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        M.m = str;
        if (z) {
            charSequence = xo6.M0(2131750414, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        jxc jxcVar = (jxc) view;
        jxcVar.getClass();
        int i = l8c.s6;
        h8c h8cVar = jxcVar.f0;
        int u0 = l8c.u0(i, h8cVar);
        int u02 = l8c.u0(l8c.Rl, h8cVar);
        if (htcVar.e) {
            u0 = u02;
        }
        jxcVar.e0 = true;
        jxcVar.U = u0;
        jxcVar.V = u02;
        boolean z2 = htcVar.H == null;
        jxcVar.h0 = z2;
        if (z2 && jxcVar.g0 == null) {
            jxcVar.g0 = nxc.m(jxcVar.getContext(), h8cVar);
        }
        jxcVar.d(htcVar.H, htcVar.m, htcVar.n, z);
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.y == htcVar2.y && htcVar.e == htcVar2.e && TextUtils.equals(htcVar.n, htcVar2.n);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new jxc(context, h8cVar);
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.y == htcVar2.y;
    }
}
