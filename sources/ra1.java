// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ra1 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new ra1());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        sa1 sa1Var = (sa1) view;
        TLRPC.Chat chat = (TLRPC.Chat) ggcVar.H;
        View.OnClickListener onClickListener = ggcVar.E;
        sa1Var.c = chat;
        u39 u39Var = sa1Var.b;
        u39Var.setTag(Long.valueOf(chat.id));
        sa1Var.a.x(chat, null, null, (!ve2.T(chat) || chat.megagroup) ? chat.has_geo ? jh6.M0(2131748369, null) : !ve2.t0(chat) ? jh6.M0(2131748368, null).toLowerCase() : jh6.M0(2131748365, null).toLowerCase() : !ve2.t0(chat) ? jh6.M0(2131752293, null).toLowerCase() : jh6.M0(2131752282, null).toLowerCase(), false, false);
        u39Var.setOnClickListener(onClickListener);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new sa1(context);
    }
}
