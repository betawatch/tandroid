// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ra1 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new ra1());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        sa1 sa1Var = (sa1) view;
        TLRPC.Chat chat = (TLRPC.Chat) sgcVar.H;
        View.OnClickListener onClickListener = sgcVar.E;
        sa1Var.c = chat;
        f49 f49Var = sa1Var.b;
        f49Var.setTag(Long.valueOf(chat.id));
        sa1Var.a.x(chat, null, null, (!we2.T(chat) || chat.megagroup) ? chat.has_geo ? kh6.M0(2131748377, null) : !we2.t0(chat) ? kh6.M0(2131748376, null).toLowerCase() : kh6.M0(2131748373, null).toLowerCase() : !we2.t0(chat) ? kh6.M0(2131752292, null).toLowerCase() : kh6.M0(2131752281, null).toLowerCase(), false, false);
        f49Var.setOnClickListener(onClickListener);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new sa1(context);
    }
}
