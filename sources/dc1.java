// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dc1 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new dc1());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ec1 ec1Var = (ec1) view;
        TLRPC.Chat chat = (TLRPC.Chat) zaeVar.H;
        View.OnClickListener onClickListener = zaeVar.E;
        ec1Var.c = chat;
        ic9 ic9Var = ec1Var.b;
        ic9Var.setTag(Long.valueOf(chat.id));
        ec1Var.a.t(chat, null, null, (!xg2.T(chat) || chat.megagroup) ? chat.has_geo ? oo6.M0(2131748281, null) : !xg2.t0(chat) ? oo6.M0(2131748280, null).toLowerCase() : oo6.M0(2131748277, null).toLowerCase() : !xg2.t0(chat) ? oo6.M0(2131752258, null).toLowerCase() : oo6.M0(2131752247, null).toLowerCase(), false, false);
        ic9Var.setOnClickListener(onClickListener);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new ec1(context);
    }
}
