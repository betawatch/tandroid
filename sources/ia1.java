// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ia1 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new ia1());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ja1 ja1Var = (ja1) view;
        TLRPC.Chat chat = (TLRPC.Chat) ebcVar.H;
        View.OnClickListener onClickListener = ebcVar.E;
        ja1Var.c = chat;
        jy8 jy8Var = ja1Var.b;
        jy8Var.setTag(Long.valueOf(chat.id));
        ja1Var.a.z(chat, null, null, (!de2.T(chat) || chat.megagroup) ? chat.has_geo ? nd6.M0(2131748364, null) : !de2.t0(chat) ? nd6.M0(2131748363, null).toLowerCase() : nd6.M0(2131748360, null).toLowerCase() : !de2.t0(chat) ? nd6.M0(2131752267, null).toLowerCase() : nd6.M0(2131752256, null).toLowerCase(), false, false);
        jy8Var.setOnClickListener(onClickListener);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ja1(context);
    }
}
