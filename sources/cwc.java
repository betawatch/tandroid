// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cwc extends xrc {
    static {
        xrc.h(new cwc());
    }

    public static yrc i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        yrc M = yrc.M(cwc.class);
        M.H = tLObject;
        M.y = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        M.m = str;
        if (z) {
            charSequence = uo6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        bwc bwcVar = (bwc) view;
        bwcVar.getClass();
        int i = d7c.s6;
        z6c z6cVar = bwcVar.f0;
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(d7c.Rl, z6cVar);
        if (yrcVar.e) {
            u0 = u02;
        }
        bwcVar.e0 = true;
        bwcVar.U = u0;
        bwcVar.V = u02;
        boolean z2 = yrcVar.H == null;
        bwcVar.h0 = z2;
        if (z2 && bwcVar.g0 == null) {
            bwcVar.g0 = fwc.m(bwcVar.getContext(), z6cVar);
        }
        bwcVar.d(yrcVar.H, yrcVar.m, yrcVar.n, z);
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.y == yrcVar2.y && yrcVar.e == yrcVar2.e && TextUtils.equals(yrcVar.n, yrcVar2.n);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new bwc(context, z6cVar);
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.y == yrcVar2.y;
    }
}
