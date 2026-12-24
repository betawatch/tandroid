// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kc1 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new kc1());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        lc1 lc1Var = (lc1) view;
        TLRPC.Chat chat = (TLRPC.Chat) htcVar.H;
        View.OnClickListener onClickListener = htcVar.E;
        lc1Var.c = chat;
        md9 md9Var = lc1Var.b;
        md9Var.setTag(Long.valueOf(chat.id));
        lc1Var.a.v(chat, null, null, (!hh2.T(chat) || chat.megagroup) ? chat.has_geo ? xo6.M0(2131748278, null) : !hh2.t0(chat) ? xo6.M0(2131748277, null).toLowerCase() : xo6.M0(2131748274, null).toLowerCase() : !hh2.t0(chat) ? xo6.M0(2131752258, null).toLowerCase() : xo6.M0(2131752247, null).toLowerCase(), false, false);
        md9Var.setOnClickListener(onClickListener);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new lc1(context);
    }
}
