// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bpc extends xkc {
    static {
        xkc.h(new bpc());
    }

    public static ykc i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        ykc M = ykc.M(bpc.class);
        M.H = tLObject;
        M.y = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        M.m = str;
        if (z) {
            charSequence = wi6.M0(2131750447, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        apc apcVar = (apc) view;
        apcVar.getClass();
        int i = p0c.s6;
        k0c k0cVar = apcVar.c0;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.Rl, k0cVar);
        if (ykcVar.e) {
            u0 = u02;
        }
        apcVar.b0 = true;
        apcVar.R = u0;
        apcVar.S = u02;
        boolean z2 = ykcVar.H == null;
        apcVar.e0 = z2;
        if (z2 && apcVar.d0 == null) {
            apcVar.d0 = epc.m(apcVar.getContext(), k0cVar);
        }
        apcVar.d(ykcVar.H, ykcVar.m, ykcVar.n, z);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.y == ykcVar2.y && ykcVar.e == ykcVar2.e && TextUtils.equals(ykcVar.n, ykcVar2.n);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new apc(context, k0cVar);
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.y == ykcVar2.y;
    }
}
