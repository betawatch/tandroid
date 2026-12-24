// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ra1 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new ra1());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        sa1 sa1Var = (sa1) view;
        TLRPC.Chat chat = (TLRPC.Chat) ykcVar.H;
        View.OnClickListener onClickListener = ykcVar.E;
        sa1Var.c = chat;
        w69 w69Var = sa1Var.b;
        w69Var.setTag(Long.valueOf(chat.id));
        sa1Var.a.x(chat, null, null, (!bf2.T(chat) || chat.megagroup) ? chat.has_geo ? wi6.M0(2131748311, null) : !bf2.t0(chat) ? wi6.M0(2131748310, null).toLowerCase() : wi6.M0(2131748307, null).toLowerCase() : !bf2.t0(chat) ? wi6.M0(2131752290, null).toLowerCase() : wi6.M0(2131752279, null).toLowerCase(), false, false);
        w69Var.setOnClickListener(onClickListener);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new sa1(context);
    }
}
