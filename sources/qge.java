// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qge extends kce {
    static {
        kce.h(new qge());
    }

    public static lce i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        lce M = lce.M(qge.class);
        M.H = tLObject;
        M.y = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        M.m = str;
        if (z) {
            charSequence = qo6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        pge pgeVar = (pge) view;
        pgeVar.getClass();
        int i = ord.s6;
        krd krdVar = pgeVar.f0;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.Rl, krdVar);
        if (lceVar.e) {
            u0 = u02;
        }
        pgeVar.e0 = true;
        pgeVar.U = u0;
        pgeVar.V = u02;
        boolean z2 = lceVar.H == null;
        pgeVar.h0 = z2;
        if (z2 && pgeVar.g0 == null) {
            pgeVar.g0 = tge.m(pgeVar.getContext(), krdVar);
        }
        pgeVar.d(lceVar.H, lceVar.m, lceVar.n, z);
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.y == lceVar2.y && lceVar.e == lceVar2.e && TextUtils.equals(lceVar.n, lceVar2.n);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new pge(context, krdVar);
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.y == lceVar2.y;
    }
}
