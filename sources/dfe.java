// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dfe extends yae {
    static {
        yae.h(new dfe());
    }

    public static zae i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        zae M = zae.M(dfe.class);
        M.H = tLObject;
        M.y = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        M.m = str;
        if (z) {
            charSequence = oo6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        cfe cfeVar = (cfe) view;
        cfeVar.getClass();
        int i = fqd.s6;
        bqd bqdVar = cfeVar.f0;
        int u0 = fqd.u0(i, bqdVar);
        int u02 = fqd.u0(fqd.Rl, bqdVar);
        if (zaeVar.e) {
            u0 = u02;
        }
        cfeVar.e0 = true;
        cfeVar.U = u0;
        cfeVar.V = u02;
        boolean z2 = zaeVar.H == null;
        cfeVar.h0 = z2;
        if (z2 && cfeVar.g0 == null) {
            cfeVar.g0 = gfe.m(cfeVar.getContext(), bqdVar);
        }
        cfeVar.d(zaeVar.H, zaeVar.m, zaeVar.n, z);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.y == zaeVar2.y && zaeVar.e == zaeVar2.e && TextUtils.equals(zaeVar.n, zaeVar2.n);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new cfe(context, bqdVar);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.y == zaeVar2.y;
    }
}
