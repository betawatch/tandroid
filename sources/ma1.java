// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ma1 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new ma1());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        na1 na1Var = (na1) view;
        TLRPC.Chat chat = (TLRPC.Chat) yfcVar.H;
        View.OnClickListener onClickListener = yfcVar.E;
        na1Var.c = chat;
        u29 u29Var = na1Var.b;
        u29Var.setTag(Long.valueOf(chat.id));
        na1Var.a.z(chat, null, null, (!se2.T(chat) || chat.megagroup) ? chat.has_geo ? fg6.M0(2131748386, null) : !se2.t0(chat) ? fg6.M0(2131748385, null).toLowerCase() : fg6.M0(2131748382, null).toLowerCase() : !se2.t0(chat) ? fg6.M0(2131752292, null).toLowerCase() : fg6.M0(2131752281, null).toLowerCase(), false, false);
        u29Var.setOnClickListener(onClickListener);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new na1(context);
    }
}
